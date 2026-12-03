// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kp extends lp {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ op d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(op opVar, Context context) {
        super(opVar);
        this.d = opVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // lp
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

    @Override // lp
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
                    if (e2f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (e2f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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

    @Override // lp
    public final void k() {
        byte b = this.c;
        op opVar = this.d;
        switch (b) {
            case 0:
                opVar.d(true);
                break;
            default:
                opVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp(op opVar, ys9 ys9Var) {
        super(opVar);
        this.d = opVar;
        this.e = ys9Var;
    }
}
