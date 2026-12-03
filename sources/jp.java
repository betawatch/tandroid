// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jp extends kp {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ np d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(np npVar, Context context) {
        super(npVar);
        this.d = npVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // kp
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // kp
    public final int e() {
        Location location;
        boolean z;
        long j;
        Location location2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (!((PowerManager) obj).isPowerSaveMode()) {
                    break;
                }
                break;
            default:
                ys9 ys9Var = (ys9) obj;
                nkb nkbVar = (nkb) ys9Var.d;
                LocationManager locationManager = (LocationManager) ys9Var.c;
                if (nkbVar.a > System.currentTimeMillis()) {
                    z = nkbVar.b;
                } else {
                    Context context = (Context) ys9Var.b;
                    Location location3 = null;
                    if (f2f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (f2f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 != null && (location == null || location3.getTime() > location.getTime())) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        qcc qccVar = qcc.d;
                        if (qccVar == null) {
                            qccVar = new qcc();
                            qcc.d = qccVar;
                        }
                        qcc qccVar2 = qccVar;
                        qccVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        qccVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = qccVar2.c;
                        long j2 = qccVar2.b;
                        long j3 = qccVar2.a;
                        qccVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = qccVar2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        nkbVar.b = z;
                        nkbVar.a = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    break;
                }
                break;
        }
        return 1;
    }

    @Override // kp
    public final void k() {
        byte b = this.c;
        np npVar = this.d;
        switch (b) {
            case 0:
                npVar.d(true);
                break;
            default:
                npVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(np npVar, ys9 ys9Var) {
        super(npVar);
        this.d = npVar;
        this.e = ys9Var;
    }
}
