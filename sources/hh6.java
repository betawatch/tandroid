// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hh6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hh6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                jh6 jh6Var = (jh6) this.b;
                if (location != null) {
                    Location location2 = jh6Var.s;
                    if (location2 != null && (this == jh6Var.h || this == jh6Var.n)) {
                        if (!jh6Var.E && location.distanceTo(location2) > 20.0f) {
                            jh6Var.m(location);
                            jh6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        jh6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                qp qpVar = (qp) this.b;
                if (location != null && ((f1a) qpVar.e) != null) {
                    if (d21.a) {
                        ve4.b("found location " + location);
                    }
                    qpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((zca) qpVar.a).N(location);
                        f1a f1aVar = (f1a) qpVar.e;
                        if (f1aVar != null) {
                            ol.r(f1aVar);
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
