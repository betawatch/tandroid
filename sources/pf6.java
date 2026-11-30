// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pf6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                rf6 rf6Var = (rf6) this.b;
                if (location != null) {
                    Location location2 = rf6Var.s;
                    if (location2 != null && (this == rf6Var.h || this == rf6Var.n)) {
                        if (!rf6Var.E && location.distanceTo(location2) > 20.0f) {
                            rf6Var.m(location);
                            rf6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        rf6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                ep epVar = (ep) this.b;
                if (location != null && ((q0a) epVar.e) != null) {
                    if (g11.a) {
                        ed4.b("found location " + location);
                    }
                    epVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((gba) epVar.a).P(location);
                        q0a q0aVar = (q0a) epVar.e;
                        if (q0aVar != null) {
                            hl.r(q0aVar);
                        }
                        epVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.M0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.S0);
                    locationManager.removeUpdates(themeActivity.T0);
                    themeActivity.F0(location, false);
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
