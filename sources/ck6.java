// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ck6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ck6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ek6 ek6Var = (ek6) this.b;
                if (location != null) {
                    Location location2 = ek6Var.s;
                    if (location2 != null && (this == ek6Var.h || this == ek6Var.n)) {
                        if (!ek6Var.E && location.distanceTo(location2) > 20.0f) {
                            ek6Var.m(location);
                            ek6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        ek6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                eq eqVar = (eq) this.b;
                if (location != null && ((bfa) eqVar.e) != null) {
                    if (o21.a) {
                        cg4.b("found location " + location);
                    }
                    eqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((pga) eqVar.a).q1(location);
                        bfa bfaVar = (bfa) eqVar.e;
                        if (bfaVar != null) {
                            bm.r(bfaVar);
                        }
                        eqVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.P0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.V0);
                    locationManager.removeUpdates(themeActivity.W0);
                    themeActivity.I0(location, false);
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
