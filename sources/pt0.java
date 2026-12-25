// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pt0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ cxc c;
    public final /* synthetic */ rt0 d;

    public pt0(rt0 rt0Var, LocationManager locationManager, LocationListener[] locationListenerArr, cxc cxcVar) {
        this.d = rt0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = cxcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(rt0.g(location));
    }
}
