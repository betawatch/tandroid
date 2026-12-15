// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class as0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ cnc c;
    public final /* synthetic */ cs0 d;

    public as0(cs0 cs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, cnc cncVar) {
        this.d = cs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = cncVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(cs0.g(location));
    }
}
