// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ug6 b;
    public final /* synthetic */ vg6 c;
    public final /* synthetic */ bf d;

    public /* synthetic */ eg6(ug6 ug6Var, bf bfVar, vg6 vg6Var) {
        this.b = ug6Var;
        this.d = bfVar;
        this.c = vg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.d;
        vg6 vg6Var = this.c;
        ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                bfVar.dismiss();
                ug6Var.presentFragment(vg6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(ug6Var.getParentActivity(), rf6.D0().y).getFromLocationName(ug6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        ypb ypbVar = new ypb();
                        ypbVar.address = ug6Var.y;
                        nyb nybVar = new nyb();
                        ypbVar.geo_point = nybVar;
                        nybVar.lat = address.getLatitude();
                        ypbVar.geo_point._long = address.getLongitude();
                        vg6Var.L0 = ypbVar;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                pm.h3(new eg6(ug6Var, bfVar, vg6Var));
                break;
        }
    }

    public /* synthetic */ eg6(ug6 ug6Var, vg6 vg6Var, bf bfVar) {
        this.b = ug6Var;
        this.c = vg6Var;
        this.d = bfVar;
    }
}
