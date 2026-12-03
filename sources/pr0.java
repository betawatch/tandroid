// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ qic c;
    public final /* synthetic */ rr0 d;

    public pr0(rr0 rr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qic qicVar) {
        this.d = rr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qicVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(rr0.g(location));
    }
}
