// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class as0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ xmc c;
    public final /* synthetic */ cs0 d;

    public as0(cs0 cs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, xmc xmcVar) {
        this.d = cs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = xmcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(cs0.g(location));
    }
}
