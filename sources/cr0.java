// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ vhc c;
    public final /* synthetic */ er0 d;

    public cr0(er0 er0Var, LocationManager locationManager, LocationListener[] locationListenerArr, vhc vhcVar) {
        this.d = er0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = vhcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(er0.g(location));
    }
}
