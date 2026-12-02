// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                String M0 = ue6.M0(wa2Var.b0 ? 2131748445 : 2131748443, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ue6.a0(null, null, wa2Var.b0 ? 2131748446 : 2131748444, rw6.p(wa2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(ue6.M0(2131751728, null), new fe1(this, (byte) 22));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                wa2Var.showDialog(hdVar);
            }
        }
    }
}
