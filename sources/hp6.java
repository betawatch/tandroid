// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hp6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                jp6 jp6Var = (jp6) this.b;
                if (location != null) {
                    Location location2 = jp6Var.s;
                    if (location2 != null && (this == jp6Var.h || this == jp6Var.n)) {
                        if (!jp6Var.H && location.distanceTo(location2) > 20.0f) {
                            jp6Var.m(location);
                            jp6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        jp6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                fq fqVar = (fq) this.b;
                if (location != null && ((cla) fqVar.e) != null) {
                    if (g31.a) {
                        pj4.b("found location " + location);
                    }
                    fqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((joa) fqVar.a).K0(location);
                        cla claVar = (cla) fqVar.e;
                        if (claVar != null) {
                            cm.r(claVar);
                        }
                        fqVar.c();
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
