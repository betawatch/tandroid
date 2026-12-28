// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ns0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ d8f c;
    public final /* synthetic */ ps0 d;

    public ns0(ps0 ps0Var, LocationManager locationManager, LocationListener[] locationListenerArr, d8f d8fVar) {
        this.d = ps0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = d8fVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ps0.g(location));
    }
}
