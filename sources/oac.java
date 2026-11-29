// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oac extends d6 {
    public final /* synthetic */ rac a;

    public oac(rac racVar) {
        this.a = racVar;
    }

    @Override // d6
    public final void b(int i) {
        qm5 qm5Var;
        rac racVar = this.a;
        if (i == -1) {
            if (racVar.H >= 0) {
                qm5Var = ((e) racVar).parentLayout;
                if (qm5Var.getFragmentStack().size() == 1) {
                    racVar.N0();
                    return;
                }
            }
            racVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(racVar.getParentActivity());
            TL_account.Password password = racVar.V;
            String M0 = (password == null || !password.has_password) ? nd6.M0(2131752527, null) : nd6.M0(2131752535, null);
            String M02 = nd6.M0(2131752534, null);
            String M03 = nd6.M0(2131754946, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.U = M0;
            ieVar.S = M02;
            alertDialog$Builder.j(M03, new lrb(this, (byte) 6));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            racVar.showDialog(ieVar);
            TextView textView = (TextView) ieVar.c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, null);
            }
        }
    }
}
