// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rb2 implements uf9 {
    public final /* synthetic */ tb2 a;

    public rb2(tb2 tb2Var) {
        this.a = tb2Var;
    }

    @Override // uf9
    public final void c(int i, View view) {
        TLRPC.TL_username tL_username;
        tb2 tb2Var = this.a;
        ub2 ub2Var = tb2Var.j3;
        if (!(view instanceof eg1) || (tL_username = ((eg1) view).w) == null) {
            return;
        }
        if (tL_username.editable) {
            if (ub2Var.fragmentView instanceof ScrollView) {
                ub2Var.a.smoothScrollTo(0, ub2Var.E.getTop() - bm.M(128.0f));
            }
            ub2Var.b.requestFocus();
            bm.H3(ub2Var.b);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ub2Var.getResourceProvider(), tb2Var.getContext());
        String M0 = ki6.M0(tL_username.active ? 2131743222 : 2131743229, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(tL_username.active ? 2131743221 : 2131743228, null);
        alertDialog$Builder.j(ki6.M0(tL_username.active ? 2131749046 : 2131744987, null), new cf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(ki6.M0(2131752564, null), new p32((byte) 9));
        alertDialog$Builder.o();
    }
}
