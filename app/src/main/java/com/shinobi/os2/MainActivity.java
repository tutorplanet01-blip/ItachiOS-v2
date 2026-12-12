                }
            });
        } else {
            iv.setImageResource(android.R.drawable.sym_def_app_icon);
            tv.setText(fallbackLabel);
            slot.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (isItachiSettings) openItachiSettings();
                    else openAllAppsDrawer();
                }
            });
        }
    }

    private void openAllAppsDrawer() {
        final PackageManager pm = getPackageManager();
        final String[] names = new String[allApps.size()];
        for (int i = 0; i < allApps.size(); i++) {
            names[i] = allApps.get(i).loadLabel(pm).toString();
        }
        new AlertDialog.Builder(this)
                .setTitle("UCHIHA SCROLLS (" + names.length + " APPS)")
                .setItems(names, new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int which) {
                        String pkg = allApps.get(which).activityInfo.packageName;
                        Intent launch = pm.getLaunchIntentForPackage(pkg);
                        if (launch != null) startActivity(launch);
                    }
                })
                .setNegativeButton("CLOSE", null)
                .show();
    }

    private void updateDeviceStats() {
        ActivityManager am = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        long freeMb = mi.availMem / (1024 * 1024);
        tvSystemStatus.setText("FREE RAM: " + freeMb + " MB  |  " + allApps.size() + " OG APPS");
    }

    private void openItachiCommandDialog() {
        final EditText input = new EditText(this);
        input.setHint("Type: wifi, bluetooth, apps, settings, status...");
        new AlertDialog.Builder(this)
                .setTitle("∞ ITACHI AI COMMAND")
                .setView(input)
                .setPositiveButton("EXECUTE", new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        String cmd = input.getText().toString().toLowerCase().trim();
                        tvAiPrompt.setText("> " + cmd);
                        if (cmd.contains("wifi")) toggleWifiWithGate();
                        else if (cmd.contains("blue")) toggleBluetoothWithGate();
                        else if (cmd.contains("app")) openAllAppsDrawer();
                        else if (cmd.contains("set")) openItachiSettings();
                        else {
                            updateDeviceStats();
                            Toast.makeText(MainActivity.this, "System status refreshed.", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("CANCEL", null)"

      ".show();
}
private void toggleWifiWithGate() {
final WifiManager wifi = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
final boolean target = !wifi.isWifiEnabled();
new AlertDialog.Builder(this)
.setTitle("SHARINGAN GATE")
.setMessage("Allow Itachi AI to turn Wi-Fi " + (target ? "ON" : "OFF") + "?")
.setPositiveButton("ALLOW", new DialogInterface.OnClickListener() {
@Override public void onClick(DialogInterface d, int w) { wifi.setWifiEnabled(target); }
})
.setNegativeButton("DENY", null).show();
}
private void toggleBluetoothWithGate() {
final BluetoothAdapter bt = BluetoothAdapter.getDefaultAdapter();
if (bt == null) return;
final boolean target = !bt.isEnabled();
new AlertDialog.Builder(this)
.setTitle("SHARINGAN GATE")
.setMessage("Allow Itachi AI to turn Bluetooth " + (target ? "ON" : "OFF") + "?")
.setPositiveButton("ALLOW", new DialogInterface.OnClickListener() {
@Override public void onClick(DialogInterface d, int w) { if (target) bt.enable(); else bt.disable(); }
})
.setNegativeButton("DENY", null).show();
}
private void toggleFloatingOrb() {
if (isOrbShowing && floatingOrb != null) {
wm.removeView(floatingOrb);
isOrbShowing = false;
return;
}
wm = (WindowManager) getSystemService(WINDOW_SERVICE);
TextView orb = new TextView(this);
orb.setText("∞");
orb.setTextSize(22);
orb.setTextColor(Color.parseColor("#FF3B1F"));
orb.setBackgroundColor(Color.parseColor("#DD090A0F"));
orb.setPadding(24, 14, 24, 14);
int type = (Build.VERSION.SDK_INT >= 26)
? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
: WindowManager.LayoutParams.TYPE_PHONE;
final WindowManager.LayoutParams params = new WindowManager.LayoutParams(
WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
params.gravity = Gravity.TOP | Gravity.LEFT;
params.x = 60; params.y = 140;"

"orb.setOnTouchListener(new View.OnTouchListener() {
int ix, iy; float tx, ty;
@Override public boolean onTouch(View v, MotionEvent e) {
if (e.getAction() == MotionEvent.ACTION_DOWN) { ix = params.x; iy = params.y; tx = e.getRawX(); ty = e.getRawY(); return true; }
if (e.getAction() == MotionEvent.ACTION_MOVE) { params.x = ix + (int)(e.getRawX() - tx); params.y = iy + (int)(e.getRawY() - ty); wm.updateViewLayout(floatingOrb, params); return true; }
if (e.getAction() == MotionEvent.ACTION_UP && Math.abs(e.getRawX() - tx) < 10) { openItachiSettings(); return true; }
return false;
}
});
floatingOrb = orb;
wm.addView(floatingOrb, params);
isOrbShowing = true;
}
private void openItachiSettings() {
LinearLayout box = new LinearLayout(this);
box.setOrientation(LinearLayout.VERTICAL);
box.setPadding(36, 24, 36, 24);
TextView info = new TextView(this);
info.setText("Custom Brightness Control:");
box.addView(info);
SeekBar sb = new SeekBar(this);
sb.setMax(255); sb.setProgress(150);
sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
@Override public void onProgressChanged(SeekBar s, int p, boolean f) {
if (f) {
try {
Settings.System.putInt(getContentResolver(), Settings.System.SCREEN_BRIGHTNESS_MODE, 0);
Settings.System.putInt(getContentResolver(), Settings.System.SCREEN_BRIGHTNESS, Math.max(15, p));
} catch (Exception ignored) {}
}
}
@Override public void onStartTrackingTouch(SeekBar s) {}
@Override public void onStopTrackingTouch(SeekBar s) {}
});
box.addView(sb);
new AlertDialog.Builder(this)
.setTitle("ITACHI SYSTEM HUB")
.setView(box)
.setPositiveButton("ANDROID SETTINGS", new DialogInterface.OnClickListener() {
@Override public void onClick(DialogInterface d, int w) { startActivity(new Intent(Settings.ACTION_SETTINGS)); }
})
.setNegativeButton("CLOSE", null)
.show();
}
@Override public void onBackPressed() { }
}
