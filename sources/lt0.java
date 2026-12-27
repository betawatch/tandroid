// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lt0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ ege c;
    public final /* synthetic */ nt0 d;

    public lt0(nt0 nt0Var, LocationManager locationManager, LocationListener[] locationListenerArr, ege egeVar) {
        this.d = nt0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = egeVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(nt0.g(location));
    }
}
