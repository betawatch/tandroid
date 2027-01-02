// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bf6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                df6 df6Var = (df6) this.b;
                if (location != null) {
                    Location location2 = df6Var.s;
                    if (location2 != null && (this == df6Var.h || this == df6Var.n)) {
                        if (!df6Var.H && location.distanceTo(location2) > 20.0f) {
                            df6Var.m(location);
                            df6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        df6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                sq sqVar = (sq) this.b;
                if (location != null && ((j1a) sqVar.e) != null) {
                    if (i21.a) {
                        xc4.b("found location " + location);
                    }
                    sqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((q6a) sqVar.a).k1(location);
                        j1a j1aVar = (j1a) sqVar.e;
                        if (j1aVar != null) {
                            pm.r(j1aVar);
                        }
                        sqVar.d();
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
