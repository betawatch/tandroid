// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qs0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ yvc c;
    public final /* synthetic */ ss0 d;

    public qs0(ss0 ss0Var, LocationManager locationManager, LocationListener[] locationListenerArr, yvc yvcVar) {
        this.d = ss0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = yvcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ss0.g(location));
    }
}
