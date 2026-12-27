// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hq6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                jq6 jq6Var = (jq6) this.b;
                if (location != null) {
                    Location location2 = jq6Var.s;
                    if (location2 != null && (this == jq6Var.h || this == jq6Var.n)) {
                        if (!jq6Var.H && location.distanceTo(location2) > 20.0f) {
                            jq6Var.m(location);
                            jq6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        jq6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                dr drVar = (dr) this.b;
                if (location != null && ((xia) drVar.e) != null) {
                    if (z31.a) {
                        lk4.b("found location " + location);
                    }
                    drVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((toa) drVar.a).F1(location);
                        xia xiaVar = (xia) drVar.e;
                        if (xiaVar != null) {
                            an.r(xiaVar);
                        }
                        drVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.S0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.Y0);
                    locationManager.removeUpdates(themeActivity.Z0);
                    themeActivity.P0(location, false);
                    break;
                }
                break;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        byte b = this.a;
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        byte b = this.a;
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        byte b = this.a;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }

    private final void e(String str) {
    }

    private final void f(String str) {
    }

    private final void g(String str, int i, Bundle bundle) {
    }

    private final void h(String str, int i, Bundle bundle) {
    }

    private final void i(String str, int i, Bundle bundle) {
    }
}
