// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class na2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ wa2 b;

    public na2(wa2 wa2Var, Context context) {
        this.b = wa2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        wa2 wa2Var = this.b;
        if (i == -1) {
            wa2Var.finishFragment();
            return;
        }
        if (i == 1) {
            oqa oqaVar = wa2Var.r;
            if (oqaVar == null || !oqaVar.y.f) {
                String K = ae2.K(wa2Var.Y, false);
                if (!wa2Var.W || TextUtils.isEmpty(K)) {
                    wa2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wa2Var.getResourceProvider(), this.a);
                String M0 = ue6.M0(wa2Var.b0 ? 2131748448 : 2131748446, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ue6.a0(null, null, wa2Var.b0 ? 2131748449 : 2131748447, rw6.p(wa2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(ue6.M0(2131751728, null), new fe1(this, (byte) 22));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                wa2Var.showDialog(hdVar);
            }
        }
    }
}
