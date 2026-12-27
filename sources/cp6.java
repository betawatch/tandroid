// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp6 implements ohe, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp6 b;

    public /* synthetic */ cp6(wp6 wp6Var, byte b) {
        this.a = b;
        this.b = wp6Var;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wp6 wp6Var = this.b;
        lce lceVar = (lce) obj;
        int i = lceVar.d;
        byte b = 3;
        if (i != 1 && lceVar.c != wp6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wp6Var.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131752637, null);
                alertDialog$Builder.a.X = qo6.M0(2131752638, null);
                alertDialog$Builder.j(qo6.M0(2131745885, null), new cp6(wp6Var, b));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                wp6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (wp6Var.x != null && lceVar.c != wp6Var.f) {
            wp6Var.x = null;
            wp6Var.a.j3.O(true);
            return;
        }
        xp6 xp6Var = new xp6(8);
        TLRPC.GeoPoint geoPoint = wp6Var.x;
        if (geoPoint != null) {
            b2c b2cVar = new b2c();
            b2cVar.address = wp6Var.y;
            TLRPC.GeoPoint geoPoint2 = wp6Var.x;
            b2cVar.geo_point = geoPoint2;
            xp6Var.L0 = b2cVar;
            geoPoint = geoPoint2;
        }
        xp6Var.P0 = new j04(wp6Var, xp6Var, (byte) 25);
        if (geoPoint != null || TextUtils.isEmpty(wp6Var.y)) {
            wp6Var.presentFragment(xp6Var);
            return;
        }
        df dfVar = new df(3, null, wp6Var.getParentActivity());
        dfVar.m0 = false;
        dfVar.r(200L);
        Utilities.g.b(new ap6(wp6Var, xp6Var, dfVar));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        wp6 wp6Var = this.b;
        switch (b) {
            case 1:
                wp6Var.j0();
                break;
            case 2:
                wp6Var.finishFragment();
                break;
            default:
                wp6Var.b.b(true);
                TLRPC.UserFull c2 = wp6Var.getMessagesController().c2(wp6Var.getUserConfig().e());
                xuc xucVar = new xuc();
                if (c2 != null) {
                    c2.business_location = null;
                    c2.flags2 &= -3;
                }
                wp6Var.getConnectionsManager().sendRequest(xucVar, new jp6(wp6Var, (byte) 1));
                break;
        }
    }
}
