// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dq6 b;
    public final /* synthetic */ eq6 c;
    public final /* synthetic */ ef d;

    public /* synthetic */ hp6(dq6 dq6Var, ef efVar, eq6 eq6Var) {
        this.b = dq6Var;
        this.d = efVar;
        this.c = eq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.d;
        eq6 eq6Var = this.c;
        dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                efVar.dismiss();
                dq6Var.presentFragment(eq6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(dq6Var.getParentActivity(), xo6.D0().y).getFromLocationName(dq6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = dq6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        eq6Var.L0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                cn.g3(new hp6(dq6Var, efVar, eq6Var));
                break;
        }
    }

    public /* synthetic */ hp6(dq6 dq6Var, eq6 eq6Var, ef efVar) {
        this.b = dq6Var;
        this.c = eq6Var;
        this.d = efVar;
    }
}
