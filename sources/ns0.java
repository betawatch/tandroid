// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ns0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ ubf c;
    public final /* synthetic */ ps0 d;

    public ns0(ps0 ps0Var, LocationManager locationManager, LocationListener[] locationListenerArr, ubf ubfVar) {
        this.d = ps0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = ubfVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ps0.g(location));
    }
}
