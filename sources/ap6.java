// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap6 implements cge, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up6 b;

    public /* synthetic */ ap6(up6 up6Var, byte b) {
        this.a = b;
        this.b = up6Var;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        up6 up6Var = this.b;
        zae zaeVar = (zae) obj;
        int i = zaeVar.d;
        byte b = 3;
        if (i != 1 && zaeVar.c != up6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(up6Var.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131752637, null);
                alertDialog$Builder.a.X = oo6.M0(2131752638, null);
                alertDialog$Builder.j(oo6.M0(2131745885, null), new ap6(up6Var, b));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                up6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (up6Var.x != null && zaeVar.c != up6Var.f) {
            up6Var.x = null;
            up6Var.a.j3.O(true);
            return;
        }
        vp6 vp6Var = new vp6(8);
        TLRPC.GeoPoint geoPoint = up6Var.x;
        if (geoPoint != null) {
            u0c u0cVar = new u0c();
            u0cVar.address = up6Var.y;
            TLRPC.GeoPoint geoPoint2 = up6Var.x;
            u0cVar.geo_point = geoPoint2;
            vp6Var.L0 = u0cVar;
            geoPoint = geoPoint2;
        }
        vp6Var.P0 = new i04(up6Var, vp6Var, (byte) 25);
        if (geoPoint != null || TextUtils.isEmpty(up6Var.y)) {
            up6Var.presentFragment(vp6Var);
            return;
        }
        df dfVar = new df(3, null, up6Var.getParentActivity());
        dfVar.m0 = false;
        dfVar.r(200L);
        Utilities.g.b(new yo6(up6Var, vp6Var, dfVar));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        up6 up6Var = this.b;
        switch (b) {
            case 1:
                up6Var.j0();
                break;
            case 2:
                up6Var.finishFragment();
                break;
            default:
                up6Var.b.b(true);
                TLRPC.UserFull c2 = up6Var.getMessagesController().c2(up6Var.getUserConfig().e());
                ptc ptcVar = new ptc();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                up6Var.getConnectionsManager().sendRequest(ptcVar, new hp6(up6Var, (byte) 1));
                break;
        }
    }
}
