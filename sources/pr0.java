// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ fkc c;
    public final /* synthetic */ rr0 d;

    public pr0(rr0 rr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, fkc fkcVar) {
        this.d = rr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = fkcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(rr0.g(location));
    }
}
