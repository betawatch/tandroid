// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kb2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ tb2 b;

    public kb2(tb2 tb2Var, Context context) {
        this.b = tb2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        tb2 tb2Var = this.b;
        if (i == -1) {
            tb2Var.finishFragment();
            return;
        }
        if (i == 1) {
            gxa gxaVar = tb2Var.r;
            if (gxaVar == null || !gxaVar.y.f) {
                String K = bf2.K(tb2Var.Y, false);
                if (!tb2Var.W || TextUtils.isEmpty(K)) {
                    tb2Var.f0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), this.a);
                String M0 = wi6.M0(tb2Var.b0 ? 2131748371 : 2131748369, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.W2(wi6.a0(null, null, tb2Var.b0 ? 2131748372 : 2131748370, j47.o(tb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(wi6.M0(2131751727, null), new bf1(this, (byte) 22));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                tb2Var.showDialog(deVar);
            }
        }
    }
}
