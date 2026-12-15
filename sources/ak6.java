// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ak6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ak6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ck6 ck6Var = (ck6) this.b;
                if (location != null) {
                    Location location2 = ck6Var.s;
                    if (location2 != null && (this == ck6Var.h || this == ck6Var.n)) {
                        if (!ck6Var.E && location.distanceTo(location2) > 20.0f) {
                            ck6Var.m(location);
                            ck6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        ck6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                eq eqVar = (eq) this.b;
                if (location != null && ((afa) eqVar.e) != null) {
                    if (o21.a) {
                        cg4.b("found location " + location);
                    }
                    eqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((nga) eqVar.a).q1(location);
                        afa afaVar = (afa) eqVar.e;
                        if (afaVar != null) {
                            bm.r(afaVar);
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
