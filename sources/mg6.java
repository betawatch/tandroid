// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class mg6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mg6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                og6 og6Var = (og6) this.b;
                if (location != null) {
                    Location location2 = og6Var.s;
                    if (location2 != null && (this == og6Var.h || this == og6Var.n)) {
                        if (!og6Var.E && location.distanceTo(location2) > 20.0f) {
                            og6Var.m(location);
                            og6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        og6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                dp dpVar = (dp) this.b;
                if (location != null && ((n0a) dpVar.e) != null) {
                    if (r11.a) {
                        zd4.b("found location " + location);
                    }
                    dpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((kca) dpVar.a).V(location);
                        n0a n0aVar = (n0a) dpVar.e;
                        if (n0aVar != null) {
                            gl.r(n0aVar);
                        }
                        dpVar.c();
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
