// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ag6 b;
    public final /* synthetic */ bg6 c;
    public final /* synthetic */ hd d;

    public /* synthetic */ ef6(ag6 ag6Var, hd hdVar, bg6 bg6Var) {
        this.b = ag6Var;
        this.d = hdVar;
        this.c = bg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.d;
        bg6 bg6Var = this.c;
        ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                hdVar.dismiss();
                ag6Var.presentFragment(bg6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(ag6Var.getParentActivity(), ve6.D0().y).getFromLocationName(ag6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
                        tL_channelLocation.address = ag6Var.y;
                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                        tL_channelLocation.geo_point = tL_geoPoint;
                        tL_geoPoint.lat = address.getLatitude();
                        tL_channelLocation.geo_point._long = address.getLongitude();
                        bg6Var.I0 = tL_channelLocation;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                gl.d3(new ef6(ag6Var, hdVar, bg6Var));
                break;
        }
    }

    public /* synthetic */ ef6(ag6 ag6Var, bg6 bg6Var, hd hdVar) {
        this.b = ag6Var;
        this.c = bg6Var;
        this.d = hdVar;
    }
}
