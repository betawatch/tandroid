// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ur0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ mkc c;
    public final /* synthetic */ wr0 d;

    public ur0(wr0 wr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, mkc mkcVar) {
        this.d = wr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = mkcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(wr0.g(location));
    }
}
