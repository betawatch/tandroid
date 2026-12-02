// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nf1 implements ac9 {
    public final /* synthetic */ wf1 a;

    public nf1(wf1 wf1Var) {
        this.a = wf1Var;
    }

    @Override // ac9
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
        String M0 = pf6.M0(tL_username.active ? 2131743305 : 2131743312, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(tL_username.active ? 2131743303 : 2131743310, null);
        alertDialog$Builder.j(pf6.M0(tL_username.active ? 2131749071 : 2131745068, null), new mn((Object) this, (Object) tL_username, i, (Object) view, (byte) 2));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new on0((byte) 20));
        alertDialog$Builder.o();
    }
}
