// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bs0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ xjf c;
    public final /* synthetic */ ds0 d;

    public bs0(ds0 ds0Var, LocationManager locationManager, LocationListener[] locationListenerArr, xjf xjfVar) {
        this.d = ds0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = xjfVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(ds0.g(location));
    }
}
