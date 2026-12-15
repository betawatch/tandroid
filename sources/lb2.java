// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lb2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ub2 b;

    public lb2(ub2 ub2Var, Context context) {
        this.b = ub2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        ub2 ub2Var = this.b;
        if (i == -1) {
            ub2Var.finishFragment();
            return;
        }
        if (i == 1) {
            fva fvaVar = ub2Var.r;
            if (fvaVar == null || !fvaVar.y.f) {
                String K = bf2.K(ub2Var.Y, false);
                if (!ub2Var.W || TextUtils.isEmpty(K)) {
                    ub2Var.f0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ub2Var.getResourceProvider(), this.a);
                String M0 = ii6.M0(ub2Var.b0 ? 2131748420 : 2131748418, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(ii6.a0(null, null, ub2Var.b0 ? 2131748421 : 2131748419, e37.o(ub2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(ii6.M0(2131751730, null), new ff1(this, (byte) 21));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                ub2Var.showDialog(deVar);
            }
        }
    }
}
