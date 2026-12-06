// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tf1 implements qd9 {
    public final /* synthetic */ cg1 a;

    public tf1(cg1 cg1Var) {
        this.a = cg1Var;
    }

    @Override // qd9
    public final void d(int i, View view) {
        boolean z = view instanceof yf1;
        cg1 cg1Var = this.a;
        if (!z) {
            if (view instanceof wf1) {
                cg1Var.d0(true);
                return;
            }
            return;
        }
        yf1 yf1Var = (yf1) view;
        TLRPC.TL_username tL_username = yf1Var.w;
        if (tL_username == null || yf1Var.r) {
            return;
        }
        if (tL_username.editable && cg1Var.y == 0) {
            cg1Var.b.C0(0);
            cg1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cg1Var.getResourceProvider(), cg1Var.getParentActivity());
        String M0 = fg6.M0(tL_username.active ? 2131743261 : 2131743268, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(tL_username.active ? 2131743259 : 2131743266, null);
        alertDialog$Builder.j(fg6.M0(tL_username.active ? 2131749072 : 2131745026, null), new sn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new un0((byte) 20));
        alertDialog$Builder.o();
    }
}
