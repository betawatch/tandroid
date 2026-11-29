// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ff6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                hf6 hf6Var = (hf6) this.b;
                if (location != null) {
                    Location location2 = hf6Var.s;
                    if (location2 != null && (this == hf6Var.h || this == hf6Var.n)) {
                        if (!hf6Var.E && location.distanceTo(location2) > 20.0f) {
                            hf6Var.m(location);
                            hf6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        hf6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                eq eqVar = (eq) this.b;
                if (location != null && ((xy9) eqVar.e) != null) {
                    if (f21.a) {
                        fd4.b("found location " + location);
                    }
                    eqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((faa) eqVar.a).O(location);
                        xy9 xy9Var = (xy9) eqVar.e;
                        if (xy9Var != null) {
                            hm.r(xy9Var);
                        }
                        eqVar.c();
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
                    themeActivity.G0(location, false);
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
