// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
            aua auaVar = tb2Var.r;
            if (auaVar == null || !auaVar.y.f) {
                String K = we2.K(tb2Var.Y, false);
                if (!tb2Var.W || TextUtils.isEmpty(K)) {
                    tb2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb2Var.getResourceProvider(), this.a);
                String M0 = kh6.M0(tb2Var.b0 ? 2131748437 : 2131748435, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(kh6.a0(null, null, tb2Var.b0 ? 2131748438 : 2131748436, j07.o(tb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(kh6.M0(2131751729, null), new cf1(this, (byte) 22));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                tb2Var.showDialog(deVar);
            }
        }
    }
}
