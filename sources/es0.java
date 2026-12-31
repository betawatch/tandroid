// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class es0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ yjf c;
    public final /* synthetic */ gs0 d;

    public es0(gs0 gs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, yjf yjfVar) {
        this.d = gs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = yjfVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(gs0.g(location));
    }
}
