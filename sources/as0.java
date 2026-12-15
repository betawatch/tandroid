// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class as0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ qmc c;
    public final /* synthetic */ cs0 d;

    public as0(cs0 cs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qmc qmcVar) {
        this.d = cs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qmcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(cs0.g(location));
    }
}
