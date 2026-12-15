// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nj6 b;
    public final /* synthetic */ oj6 c;
    public final /* synthetic */ de d;

    public /* synthetic */ ri6(nj6 nj6Var, de deVar, oj6 oj6Var) {
        this.b = nj6Var;
        this.d = deVar;
        this.c = oj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        oj6 oj6Var = this.c;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                nj6Var.presentFragment(oj6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(nj6Var.getParentActivity(), ii6.D0().y).getFromLocationName(nj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = nj6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        oj6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new ri6(nj6Var, deVar, oj6Var));
                break;
        }
    }

    public /* synthetic */ ri6(nj6 nj6Var, oj6 oj6Var, de deVar) {
        this.b = nj6Var;
        this.c = oj6Var;
        this.d = deVar;
    }
}
