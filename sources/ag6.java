// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag6 implements oic, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ ag6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ug6 ug6Var = this.b;
        cec cecVar = (cec) obj;
        int i = cecVar.d;
        byte b = 3;
        if (i != 1 && cecVar.c != ug6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ug6Var.getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131752667, null);
                alertDialog$Builder.a.U = pf6.M0(2131752668, null);
                alertDialog$Builder.j(pf6.M0(2131746035, null), new ag6(ug6Var, b));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                ug6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (ug6Var.x != null && cecVar.c != ug6Var.f) {
            ug6Var.x = null;
            ug6Var.a.g3.O(true);
            return;
        }
        vg6 vg6Var = new vg6(8);
        TLRPC.GeoPoint geoPoint = ug6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = ug6Var.y;
            TLRPC.GeoPoint geoPoint2 = ug6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            vg6Var.I0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        vg6Var.M0 = new x54(ug6Var, vg6Var, (byte) 21);
        if (geoPoint != null || TextUtils.isEmpty(ug6Var.y)) {
            ug6Var.presentFragment(vg6Var);
            return;
        }
        pd pdVar = new pd(3, null, ug6Var.getParentActivity());
        pdVar.j0 = false;
        pdVar.q(200L);
        Utilities.g.c(new yf6(ug6Var, vg6Var, pdVar));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ug6 ug6Var = this.b;
        switch (b) {
            case 1:
                ug6Var.b0();
                break;
            case 2:
                ug6Var.finishFragment();
                break;
            default:
                ug6Var.b.b(true);
                TLRPC.UserFull Y1 = ug6Var.getMessagesController().Y1(ug6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                ug6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new hg6(ug6Var, (byte) 1));
                break;
        }
    }
}
