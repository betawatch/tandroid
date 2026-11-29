// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pa2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ya2 b;

    public pa2(ya2 ya2Var, Context context) {
        this.b = ya2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        ya2 ya2Var = this.b;
        if (i == -1) {
            ya2Var.finishFragment();
            return;
        }
        if (i == 1) {
            hoa hoaVar = ya2Var.r;
            if (hoaVar == null || !hoaVar.y.f) {
                String K = de2.K(ya2Var.Y, false);
                if (!ya2Var.W || TextUtils.isEmpty(K)) {
                    ya2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ya2Var.getResourceProvider(), this.a);
                String M0 = nd6.M0(ya2Var.b0 ? 2131748424 : 2131748422, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = hm.S2(nd6.a0(null, null, ya2Var.b0 ? 2131748425 : 2131748423, ow6.o(ya2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(nd6.M0(2131751704, null), new yc1(this, (byte) 24));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ya2Var.showDialog(ieVar);
            }
        }
    }
}
