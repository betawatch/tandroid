// default package

import android.text.TextUtils;
import java.io.Serializable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateBusinessLocation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp6 implements iyc, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq6 b;

    public /* synthetic */ jp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dq6 dq6Var = this.b;
        htc htcVar = (htc) obj;
        int i = htcVar.d;
        byte b = 3;
        if (i != 1 && htcVar.c != dq6Var.f) {
            if (i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dq6Var.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131752637, null);
                alertDialog$Builder.a.X = xo6.M0(2131752638, null);
                alertDialog$Builder.j(xo6.M0(2131745882, null), new jp6(dq6Var, b));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                dq6Var.showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        if (dq6Var.x != null && htcVar.c != dq6Var.f) {
            dq6Var.x = null;
            dq6Var.a.j3.O(true);
            return;
        }
        eq6 eq6Var = new eq6(8);
        TLRPC.GeoPoint geoPoint = dq6Var.x;
        if (geoPoint != null) {
            TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
            tL_channelLocation.address = dq6Var.y;
            TLRPC.GeoPoint geoPoint2 = dq6Var.x;
            tL_channelLocation.geo_point = geoPoint2;
            eq6Var.L0 = tL_channelLocation;
            geoPoint = geoPoint2;
        }
        eq6Var.P0 = new x44(dq6Var, eq6Var, (byte) 24);
        if (geoPoint != null || TextUtils.isEmpty(dq6Var.y)) {
            dq6Var.presentFragment(eq6Var);
            return;
        }
        ef efVar = new ef(3, null, dq6Var.getParentActivity());
        efVar.m0 = false;
        efVar.r(200L);
        Utilities.g.b(new hp6(dq6Var, eq6Var, efVar));
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dq6 dq6Var = this.b;
        switch (b) {
            case 1:
                dq6Var.i0();
                break;
            case 2:
                dq6Var.finishFragment();
                break;
            default:
                dq6Var.b.b(true);
                TLRPC.UserFull b2 = dq6Var.getMessagesController().b2(dq6Var.getUserConfig().e());
                TLMethod_account_updateBusinessLocation tLMethod_account_updateBusinessLocation = new TLMethod_account_updateBusinessLocation();
                if (b2 != null) {
                    b2.business_location = null;
                    b2.flags2 &= -3;
                }
                dq6Var.getConnectionsManager().sendRequest(tLMethod_account_updateBusinessLocation, new qp6(dq6Var, (byte) 1));
                break;
        }
    }
}
