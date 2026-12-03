// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class or0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ qic c;
    public final /* synthetic */ qr0 d;

    public or0(qr0 qr0Var, LocationManager locationManager, LocationListener[] locationListenerArr, qic qicVar) {
        this.d = qr0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = qicVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(qr0.g(location));
    }
}
