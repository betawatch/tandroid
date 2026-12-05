// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bfc extends d6 {
    public final /* synthetic */ efc a;

    public bfc(efc efcVar) {
        this.a = efcVar;
    }

    @Override // d6
    public final void b(int i) {
        zo5 zo5Var;
        efc efcVar = this.a;
        if (i == -1) {
            if (efcVar.H >= 0) {
                zo5Var = ((e) efcVar).parentLayout;
                if (zo5Var.getFragmentStack().size() == 1) {
                    efcVar.N0();
                    return;
                }
            }
            efcVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(efcVar.getParentActivity());
            TL_account.Password password = efcVar.V;
            String M0 = (password == null || !password.has_password) ? ag6.M0(2131752551, null) : ag6.M0(2131752559, null);
            String M02 = ag6.M0(2131752558, null);
            String M03 = ag6.M0(2131754946, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.U = M0;
            qdVar.S = M02;
            alertDialog$Builder.j(M03, new t0c(this, (byte) 3));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            efcVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
            }
        }
    }
}
