// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cf6 b;
    public final /* synthetic */ df6 c;
    public final /* synthetic */ id d;

    public /* synthetic */ ge6(cf6 cf6Var, id idVar, df6 df6Var) {
        this.b = cf6Var;
        this.d = idVar;
        this.c = df6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id idVar = this.d;
        df6 df6Var = this.c;
        cf6 cf6Var = this.b;
        switch (b) {
            case 0:
                idVar.dismiss();
                cf6Var.presentFragment(df6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(cf6Var.getParentActivity(), xd6.D0().y).getFromLocationName(cf6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = cf6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        df6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                hl.d3(new ge6(cf6Var, idVar, df6Var));
                break;
        }
    }

    public /* synthetic */ ge6(cf6 cf6Var, df6 df6Var, id idVar) {
        this.b = cf6Var;
        this.c = df6Var;
        this.d = idVar;
    }
}
