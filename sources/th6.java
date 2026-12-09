// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pi6 b;
    public final /* synthetic */ qi6 c;
    public final /* synthetic */ de d;

    public /* synthetic */ th6(pi6 pi6Var, de deVar, qi6 qi6Var) {
        this.b = pi6Var;
        this.d = deVar;
        this.c = qi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.d;
        qi6 qi6Var = this.c;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                pi6Var.presentFragment(qi6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pi6Var.getParentActivity(), kh6.D0().y).getFromLocationName(pi6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = pi6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        qi6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                bm.f3(new th6(pi6Var, deVar, qi6Var));
                break;
        }
    }

    public /* synthetic */ th6(pi6 pi6Var, qi6 qi6Var, de deVar) {
        this.b = pi6Var;
        this.c = qi6Var;
        this.d = deVar;
    }
}
