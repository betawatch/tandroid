// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh6 implements vkc, ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi6 b;

    public /* synthetic */ uh6(oi6 oi6Var, byte b) {
        this.a = b;
        this.b = oi6Var;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        oi6 oi6Var = this.b;
        ggc ggcVar = (ggc) obj;
        int i = ggcVar.d;
        byte b = 3;
        if (i != 1 && ggcVar.c != oi6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oi6Var.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131752669, null);
                alertDialog$Builder.a.U = jh6.M0(2131752670, null);
                alertDialog$Builder.j(jh6.M0(2131745979, null), new uh6(oi6Var, b));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                oi6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (oi6Var.x != null && ggcVar.c != oi6Var.f) {
            oi6Var.x = null;
            oi6Var.a.h3.O(true);
            return;
        }
        pi6 pi6Var = new pi6(8);
        TLRPC.GeoPoint geoPoint = oi6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = oi6Var.y;
            TLRPC.GeoPoint geoPoint2 = oi6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            pi6Var.I0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        pi6Var.M0 = new e64(oi6Var, pi6Var, (byte) 21);
        if (geoPoint != null || TextUtils.isEmpty(oi6Var.y)) {
            oi6Var.presentFragment(pi6Var);
            return;
        }
        ce ceVar = new ce(3, null, oi6Var.getParentActivity());
        ceVar.j0 = false;
        ceVar.r(200L);
        Utilities.g.b(new sh6(oi6Var, pi6Var, ceVar));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        oi6 oi6Var = this.b;
        switch (b) {
            case 1:
                oi6Var.c0();
                break;
            case 2:
                oi6Var.finishFragment();
                break;
            default:
                oi6Var.b.b(true);
                TLRPC.UserFull Y1 = oi6Var.getMessagesController().Y1(oi6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                oi6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new bi6(oi6Var, (byte) 1));
                break;
        }
    }
}
