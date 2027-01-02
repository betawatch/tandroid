// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lq extends mq {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ pq d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(pq pqVar, Context context) {
        super(pqVar);
        this.d = pqVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // mq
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

    @Override // mq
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
                lu6 lu6Var = (lu6) obj;
                lcb lcbVar = (lcb) lu6Var.d;
                LocationManager locationManager = (LocationManager) lu6Var.c;
                if (lcbVar.a > System.currentTimeMillis()) {
                    z = lcbVar.b;
                } else {
                    Context context = (Context) lu6Var.b;
                    Location location3 = null;
                    if (p6i.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (p6i.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        sdf sdfVar = sdf.d;
                        if (sdfVar == null) {
                            sdfVar = new sdf();
                            sdf.d = sdfVar;
                        }
                        sdf sdfVar2 = sdfVar;
                        sdfVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        sdfVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = sdfVar2.c;
                        long j2 = sdfVar2.b;
                        long j3 = sdfVar2.a;
                        sdfVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = sdfVar2.b;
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
                        lcbVar.b = z;
                        lcbVar.a = j;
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

    @Override // mq
    public final void k() {
        byte b = this.c;
        pq pqVar = this.d;
        switch (b) {
            case 0:
                pqVar.d(true);
                break;
            default:
                pqVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(pq pqVar, lu6 lu6Var) {
        super(pqVar);
        this.d = pqVar;
        this.e = lu6Var;
    }
}
