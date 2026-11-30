// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ke6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ke6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                me6 me6Var = (me6) this.b;
                if (location != null) {
                    Location location2 = me6Var.s;
                    if (location2 != null && (this == me6Var.h || this == me6Var.n)) {
                        if (!me6Var.E && location.distanceTo(location2) > 20.0f) {
                            me6Var.m(location);
                            me6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        me6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                ep epVar = (ep) this.b;
                if (location != null && ((jz9) epVar.e) != null) {
                    if (g11.a) {
                        yc4.b("found location " + location);
                    }
                    epVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((aaa) epVar.a).T(location);
                        jz9 jz9Var = (jz9) epVar.e;
                        if (jz9Var != null) {
                            gl.r(jz9Var);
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
