// default package

import android.view.View;
import android.widget.ScrollView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rb2 implements of9 {
    public final /* synthetic */ tb2 a;

    public rb2(tb2 tb2Var) {
        this.a = tb2Var;
    }

    @Override // of9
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
        String M0 = fi6.M0(tL_username.active ? 2131743222 : 2131743229, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(tL_username.active ? 2131743221 : 2131743228, null);
        alertDialog$Builder.j(fi6.M0(tL_username.active ? 2131749046 : 2131744987, null), new cf((Object) this, (Object) tL_username, (Object) view, (byte) 27));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new p32((byte) 9));
        alertDialog$Builder.o();
    }
}
