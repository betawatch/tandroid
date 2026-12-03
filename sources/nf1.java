// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nf1 implements zb9 {
    public final /* synthetic */ wf1 a;

    public nf1(wf1 wf1Var) {
        this.a = wf1Var;
    }

    @Override // zb9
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
        String M0 = of6.M0(tL_username.active ? 2131743305 : 2131743312, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(tL_username.active ? 2131743303 : 2131743310, null);
        alertDialog$Builder.j(of6.M0(tL_username.active ? 2131749071 : 2131745068, null), new mn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(of6.M0(2131752562, null), new on0((byte) 20));
        alertDialog$Builder.o();
    }
}
