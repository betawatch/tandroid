// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class id2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ qd2 b;

    public id2(qd2 qd2Var, Context context) {
        this.b = qd2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        qd2 qd2Var = this.b;
        if (i == -1) {
            qd2Var.finishFragment();
            return;
        }
        if (i == 1) {
            q4b q4bVar = qd2Var.r;
            if (q4bVar == null || !q4bVar.y.f) {
                String K = yg2.K(qd2Var.b0, false);
                if (!qd2Var.Z || TextUtils.isEmpty(K)) {
                    qd2Var.n0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qd2Var.getResourceProvider(), this.a);
                String M0 = qo6.M0(qd2Var.e0 ? 2131748341 : 2131748339, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(qo6.a0(null, null, qd2Var.e0 ? 2131748342 : 2131748340, qz6.p(qd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(qo6.M0(2131751694, null), new ue1(this, (byte) 24));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                qd2Var.showDialog(dfVar);
            }
        }
    }
}
