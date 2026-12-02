// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
