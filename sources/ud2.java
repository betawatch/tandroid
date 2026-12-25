// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ud2 implements in9 {
    public final /* synthetic */ wd2 a;

    public ud2(wd2 wd2Var) {
        this.a = wd2Var;
    }

    @Override // in9
    public final void d(int i, View view) {
        TLRPC.TL_username tL_username;
        wd2 wd2Var = this.a;
        xd2 xd2Var = wd2Var.l3;
        if (!(view instanceof uh1) || (tL_username = ((uh1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (xd2Var.fragmentView instanceof ScrollView) {
                xd2Var.a.smoothScrollTo(0, xd2Var.H.getTop() - cn.M(128.0f));
            }
            xd2Var.b.requestFocus();
            cn.I3(xd2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.getResourceProvider(), wd2Var.getContext());
        String M0 = uo6.M0(tL_username.active ? 2131743113 : 2131743120, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(tL_username.active ? 2131743112 : 2131743119, null);
        alertDialog$Builder.j(uo6.M0(tL_username.active ? 2131748967 : 2131744909, null), new eg((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(uo6.M0(2131752532, null), new zz1((byte) 12));
        alertDialog$Builder.o();
    }
}
