// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nf1 implements hd9 {
    public final /* synthetic */ wf1 a;

    public nf1(wf1 wf1Var) {
        this.a = wf1Var;
    }

    @Override // hd9
    public final void c(int i, View view) {
        boolean z = view instanceof sf1;
        wf1 wf1Var = this.a;
        if (!z) {
            if (view instanceof qf1) {
                wf1Var.d0(true);
                return;
            }
            return;
        }
        sf1 sf1Var = (sf1) view;
        TLRPC.TL_username tL_username = sf1Var.w;
        if (tL_username == null || sf1Var.r) {
            return;
        }
        if (tL_username.editable && wf1Var.y == 0) {
            wf1Var.b.C0(0);
            wf1Var.d0(true);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wf1Var.getResourceProvider(), wf1Var.getParentActivity());
        String M0 = ag6.M0(tL_username.active ? 2131743260 : 2131743267, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(tL_username.active ? 2131743258 : 2131743265, null);
        alertDialog$Builder.j(ag6.M0(tL_username.active ? 2131749071 : 2131745025, null), new nn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new pn0((byte) 20));
        alertDialog$Builder.o();
    }
}
