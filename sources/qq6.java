// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qq6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                sq6 sq6Var = (sq6) this.b;
                if (location != null) {
                    Location location2 = sq6Var.s;
                    if (location2 != null && (this == sq6Var.h || this == sq6Var.n)) {
                        if (!sq6Var.H && location.distanceTo(location2) > 20.0f) {
                            sq6Var.m(location);
                            sq6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        sq6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                fr frVar = (fr) this.b;
                if (location != null && ((fka) frVar.e) != null) {
                    if (g41.a) {
                        tk4.b("found location " + location);
                    }
                    frVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((aqa) frVar.a).D1(location);
                        fka fkaVar = (fka) frVar.e;
                        if (fkaVar != null) {
                            cn.r(fkaVar);
                        }
                        frVar.c();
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
