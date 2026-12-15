// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class as0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ zmc c;
    public final /* synthetic */ cs0 d;

    public as0(cs0 cs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, zmc zmcVar) {
        this.d = cs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = zmcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(cs0.g(location));
    }
}
