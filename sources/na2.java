// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
            nqa nqaVar = wa2Var.r;
            if (nqaVar == null || !nqaVar.y.f) {
                String K = ae2.K(wa2Var.Y, false);
                if (!wa2Var.W || TextUtils.isEmpty(K)) {
                    wa2Var.d0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wa2Var.getResourceProvider(), this.a);
                String M0 = ve6.M0(wa2Var.b0 ? 2131748448 : 2131748446, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ve6.a0(null, null, wa2Var.b0 ? 2131748449 : 2131748447, sw6.p(wa2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(ve6.M0(2131751728, null), new fe1(this, (byte) 22));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                wa2Var.showDialog(hdVar);
            }
        }
    }
}
