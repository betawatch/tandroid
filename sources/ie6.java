// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie6 implements lgc, fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf6 b;

    public /* synthetic */ ie6(cf6 cf6Var, byte b) {
        this.a = b;
        this.b = cf6Var;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cf6 cf6Var = this.b;
        acc accVar = (acc) obj;
        int i = accVar.d;
        byte b = 3;
        if (i != 1 && accVar.c != cf6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cf6Var.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131752667, null);
                alertDialog$Builder.a.U = xd6.M0(2131752668, null);
                alertDialog$Builder.j(xd6.M0(2131746040, null), new ie6(cf6Var, b));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                cf6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (cf6Var.x != null && accVar.c != cf6Var.f) {
            cf6Var.x = null;
            cf6Var.a.g3.O(true);
            return;
        }
        df6 df6Var = new df6(8);
        TLRPC.GeoPoint geoPoint = cf6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = cf6Var.y;
            TLRPC.GeoPoint geoPoint2 = cf6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            df6Var.I0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        df6Var.M0 = new g44(cf6Var, df6Var, (byte) 21);
        if (geoPoint != null || TextUtils.isEmpty(cf6Var.y)) {
            cf6Var.presentFragment(df6Var);
            return;
        }
        id idVar = new id(3, null, cf6Var.getParentActivity());
        idVar.j0 = false;
        idVar.q(200L);
        Utilities.g.c(new ge6(cf6Var, df6Var, idVar));
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        cf6 cf6Var = this.b;
        switch (b) {
            case 1:
                cf6Var.a0();
                break;
            case 2:
                cf6Var.finishFragment();
                break;
            default:
                cf6Var.b.b(true);
                TLRPC.UserFull Y1 = cf6Var.getMessagesController().Y1(cf6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                cf6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new pe6(cf6Var, (byte) 1));
                break;
        }
    }
}
