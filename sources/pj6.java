// default package

import android.location.Address;
import android.location.Geocoder;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kk6 b;
    public final /* synthetic */ lk6 c;
    public final /* synthetic */ ze d;

    public /* synthetic */ pj6(kk6 kk6Var, ze zeVar, lk6 lk6Var) {
        this.b = kk6Var;
        this.d = zeVar;
        this.c = lk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.d;
        lk6 lk6Var = this.c;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                kk6Var.presentFragment(lk6Var);
                break;
            default:
                try {
                    List<Address> fromLocationName = new Geocoder(kk6Var.getParentActivity(), fj6.D0().y).getFromLocationName(kk6Var.y, 1);
                    if (!fromLocationName.isEmpty()) {
                        Address address = fromLocationName.get(0);
                        rwb rwbVar = new rwb();
                        rwbVar.address = kk6Var.y;
                        l3c l3cVar = new l3c();
                        rwbVar.geo_point = l3cVar;
                        l3cVar.lat = address.getLatitude();
                        rwbVar.geo_point._long = address.getLongitude();
                        lk6Var.L0 = rwbVar;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                nm.h3(new pj6(kk6Var, zeVar, lk6Var));
                break;
        }
    }

    public /* synthetic */ pj6(kk6 kk6Var, lk6 lk6Var, ze zeVar) {
        this.b = kk6Var;
        this.c = lk6Var;
        this.d = zeVar;
    }
}
