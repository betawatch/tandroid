// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements sbf, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk6 b;

    public /* synthetic */ rj6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kk6 kk6Var = this.b;
        v6f v6fVar = (v6f) obj;
        int i = v6fVar.d;
        byte b = 3;
        if (i != 1 && v6fVar.c != kk6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kk6Var.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131752637, null);
                alertDialog$Builder.a.X = fj6.M0(2131752638, null);
                alertDialog$Builder.j(fj6.M0(2131745852, null), new rj6(kk6Var, b));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                kk6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (kk6Var.x != null && v6fVar.c != kk6Var.f) {
            kk6Var.x = null;
            kk6Var.a.j3.O(true);
            return;
        }
        lk6 lk6Var = new lk6(8);
        k3c k3cVar = kk6Var.x;
        if (k3cVar != null) {
            rwb rwbVar = new rwb();
            rwbVar.address = kk6Var.y;
            k3c k3cVar2 = kk6Var.x;
            rwbVar.geo_point = k3cVar2;
            lk6Var.L0 = rwbVar;
            k3cVar = k3cVar2;
        }
        lk6Var.P0 = new jx3(kk6Var, lk6Var, (byte) 26);
        if (k3cVar != null || TextUtils.isEmpty(kk6Var.y)) {
            kk6Var.presentFragment(lk6Var);
            return;
        }
        ze zeVar = new ze(3, null, kk6Var.getParentActivity());
        zeVar.m0 = false;
        zeVar.r(200L);
        Utilities.g.b(new pj6(kk6Var, lk6Var, zeVar));
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 1:
                kk6Var.j0();
                break;
            case 2:
                kk6Var.finishFragment();
                break;
            default:
                kk6Var.b.b(true);
                l2d c2 = kk6Var.getMessagesController().c2(kk6Var.getUserConfig().e());
                xpd xpdVar = new xpd();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                kk6Var.getConnectionsManager().sendRequest(xpdVar, new yj6(kk6Var, (byte) 1));
                break;
        }
    }
}
