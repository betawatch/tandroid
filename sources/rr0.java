// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ rfc c;
    public final /* synthetic */ tr0 d;

    public rr0(tr0 tr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, rfc rfcVar) {
        this.d = tr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = rfcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(tr0.g(location));
    }
}
