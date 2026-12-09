// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cj6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cj6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ej6 ej6Var = (ej6) this.b;
                if (location != null) {
                    Location location2 = ej6Var.s;
                    if (location2 != null && (this == ej6Var.h || this == ej6Var.n)) {
                        if (!ej6Var.E && location.distanceTo(location2) > 20.0f) {
                            ej6Var.m(location);
                            ej6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        ej6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                dq dqVar = (dq) this.b;
                if (location != null && ((jea) dqVar.e) != null) {
                    if (o21.a) {
                        mf4.b("found location " + location);
                    }
                    dqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((mfa) dqVar.a).S(location);
                        jea jeaVar = (jea) dqVar.e;
                        if (jeaVar != null) {
                            bm.r(jeaVar);
                        }
                        dqVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.L0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.R0);
                    locationManager.removeUpdates(themeActivity.S0);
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
