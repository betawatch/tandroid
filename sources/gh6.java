// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gh6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gh6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                ih6 ih6Var = (ih6) this.b;
                if (location != null) {
                    Location location2 = ih6Var.s;
                    if (location2 != null && (this == ih6Var.h || this == ih6Var.n)) {
                        if (!ih6Var.E && location.distanceTo(location2) > 20.0f) {
                            ih6Var.m(location);
                            ih6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        ih6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                qp qpVar = (qp) this.b;
                if (location != null && ((e1a) qpVar.e) != null) {
                    if (d21.a) {
                        ue4.b("found location " + location);
                    }
                    qpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((yca) qpVar.a).N(location);
                        e1a e1aVar = (e1a) qpVar.e;
                        if (e1aVar != null) {
                            ol.r(e1aVar);
                        }
                        qpVar.c();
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
