// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qt0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ kyc c;
    public final /* synthetic */ st0 d;

    public qt0(st0 st0Var, LocationManager locationManager, LocationListener[] locationListenerArr, kyc kycVar) {
        this.d = st0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = kycVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(st0.g(location));
    }
}
