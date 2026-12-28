// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ pj6 b;
    public final /* synthetic */ qj6 c;
    public final /* synthetic */ ze d;

    public /* synthetic */ ui6(pj6 pj6Var, ze zeVar, qj6 qj6Var) {
        this.b = pj6Var;
        this.d = zeVar;
        this.c = qj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        qj6 qj6Var = this.c;
        pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                pj6Var.presentFragment(qj6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(pj6Var.getParentActivity(), ki6.D0().y).getFromLocationName(pj6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        jub jubVar = new jub();
                        jubVar.address = pj6Var.y;
                        u0c u0cVar = new u0c();
                        jubVar.geo_point = u0cVar;
                        u0cVar.lat = address.getLatitude();
                        jubVar.geo_point._long = address.getLongitude();
                        qj6Var.L0 = jubVar;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                nm.h3(new ui6(pj6Var, zeVar, qj6Var));
                break;
        }
    }

    public /* synthetic */ ui6(pj6 pj6Var, qj6 qj6Var, ze zeVar) {
        this.b = pj6Var;
        this.c = qj6Var;
        this.d = zeVar;
    }
}
