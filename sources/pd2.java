// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pd2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ yd2 b;

    public pd2(yd2 yd2Var, Context context) {
        this.b = yd2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        yd2 yd2Var = this.b;
        if (i == -1) {
            yd2Var.finishFragment();
            return;
        }
        if (i == 1) {
            y4b y4bVar = yd2Var.r;
            if (y4bVar == null || !y4bVar.y.f) {
                String K = hh2.K(yd2Var.b0, false);
                if (!yd2Var.Z || TextUtils.isEmpty(K)) {
                    yd2Var.m0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yd2Var.getResourceProvider(), this.a);
                String M0 = xo6.M0(yd2Var.e0 ? 2131748338 : 2131748336, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(xo6.a0(null, null, yd2Var.e0 ? 2131748339 : 2131748337, yz6.o(yd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(xo6.M0(2131751694, null), new af1(this, (byte) 24));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                yd2Var.showDialog(efVar);
            }
        }
    }
}
