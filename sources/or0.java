// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class or0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ pic c;
    public final /* synthetic */ qr0 d;

    public or0(qr0 qr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, pic picVar) {
        this.d = qr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = picVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(qr0.g(location));
    }
}
