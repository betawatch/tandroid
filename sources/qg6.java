// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg6 implements kkc, td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ qg6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kh6 kh6Var = this.b;
        yfc yfcVar = (yfc) obj;
        int i = yfcVar.d;
        byte b = 3;
        if (i != 1 && yfcVar.c != kh6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh6Var.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131752668, null);
                alertDialog$Builder.a.U = fg6.M0(2131752669, null);
                alertDialog$Builder.j(fg6.M0(2131745996, null), new qg6(kh6Var, b));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                kh6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (kh6Var.x != null && yfcVar.c != kh6Var.f) {
            kh6Var.x = null;
            kh6Var.a.h3.O(true);
            return;
        }
        lh6 lh6Var = new lh6(8);
        TLRPC.GeoPoint geoPoint = kh6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = kh6Var.y;
            TLRPC.GeoPoint geoPoint2 = kh6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            lh6Var.I0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        lh6Var.M0 = new c64(kh6Var, lh6Var, (byte) 21);
        if (geoPoint != null || TextUtils.isEmpty(kh6Var.y)) {
            kh6Var.presentFragment(lh6Var);
            return;
        }
        wd wdVar = new wd(3, null, kh6Var.getParentActivity());
        wdVar.j0 = false;
        wdVar.t(200L);
        Utilities.g.b(new og6(kh6Var, lh6Var, wdVar));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 1:
                kh6Var.b0();
                break;
            case 2:
                kh6Var.finishFragment();
                break;
            default:
                kh6Var.b.b(true);
                TLRPC.UserFull Y1 = kh6Var.getMessagesController().Y1(kh6Var.getUserConfig().e());
                TL_account.updateBusinessLocation updatebusinesslocation = new TL_account.updateBusinessLocation();
                if (Y1 != null) {
                    Y1.business_location = null;
                    Y1.flags2 &= -3;
                }
                kh6Var.getConnectionsManager().sendRequest(updatebusinesslocation, new xg6(kh6Var, (byte) 1));
                break;
        }
    }
}
