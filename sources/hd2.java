// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hd2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ pd2 b;

    public hd2(pd2 pd2Var, Context context) {
        this.b = pd2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        pd2 pd2Var = this.b;
        if (i == -1) {
            pd2Var.finishFragment();
            return;
        }
        if (i == 1) {
            r3b r3bVar = pd2Var.r;
            if (r3bVar == null || !r3bVar.y.f) {
                String K = xg2.K(pd2Var.b0, false);
                if (!pd2Var.Z || TextUtils.isEmpty(K)) {
                    pd2Var.n0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pd2Var.getResourceProvider(), this.a);
                String M0 = oo6.M0(pd2Var.e0 ? 2131748341 : 2131748339, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(oo6.a0(null, null, pd2Var.e0 ? 2131748342 : 2131748340, cz6.p(pd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(oo6.M0(2131751694, null), new te1(this, (byte) 24));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                pd2Var.showDialog(dfVar);
            }
        }
    }
}
