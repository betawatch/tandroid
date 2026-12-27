// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lt0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ qhe c;
    public final /* synthetic */ nt0 d;

    public lt0(nt0 nt0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qhe qheVar) {
        this.d = nt0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qheVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(nt0.g(location));
    }
}
