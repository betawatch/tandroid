// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ab2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ jb2 b;

    public ab2(jb2 jb2Var, Context context) {
        this.b = jb2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        jb2 jb2Var = this.b;
        if (i == -1) {
            jb2Var.finishFragment();
            return;
        }
        if (i == 1) {
            qsa qsaVar = jb2Var.r;
            if (qsaVar == null || !qsaVar.y.f) {
                String K = ne2.K(jb2Var.Y, false);
                if (!jb2Var.W || TextUtils.isEmpty(K)) {
                    jb2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), this.a);
                String M0 = ag6.M0(jb2Var.b0 ? 2131748445 : 2131748443, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(ag6.a0(null, null, jb2Var.b0 ? 2131748446 : 2131748444, wx6.p(jb2Var.getMessagesController().P2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(ag6.M0(2131751728, null), new se1(this, (byte) 22));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                jb2Var.showDialog(qdVar);
            }
        }
    }
}
