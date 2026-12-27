// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wp6 b;
    public final /* synthetic */ xp6 c;
    public final /* synthetic */ df d;

    public /* synthetic */ ap6(wp6 wp6Var, df dfVar, xp6 xp6Var) {
        this.b = wp6Var;
        this.d = dfVar;
        this.c = xp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.d;
        xp6 xp6Var = this.c;
        wp6 wp6Var = this.b;
        switch (b) {
            case 0:
                dfVar.dismiss();
                wp6Var.presentFragment(xp6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(wp6Var.getParentActivity(), qo6.D0().y).getFromLocationName(wp6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        b2c b2cVar = new b2c();
                        b2cVar.address = wp6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        b2cVar.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        b2cVar.geo_point._long = address.getLongitude();
                        xp6Var.L0 = b2cVar;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                an.h3(new ap6(wp6Var, dfVar, xp6Var));
                break;
        }
    }

    public /* synthetic */ ap6(wp6 wp6Var, xp6 xp6Var, df dfVar) {
        this.b = wp6Var;
        this.c = xp6Var;
        this.d = dfVar;
    }
}
