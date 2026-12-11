// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rfc extends d6 {
    public final /* synthetic */ tfc a;

    public rfc(tfc tfcVar) {
        this.a = tfcVar;
    }

    @Override // d6
    public final void b(int i) {
        iq5 iq5Var;
        tfc tfcVar = this.a;
        if (i == -1) {
            if (tfcVar.J >= 0) {
                iq5Var = ((e) tfcVar).parentLayout;
                if (iq5Var.getFragmentStack().size() == 1) {
                    tfcVar.I0();
                    return;
                }
            }
            tfcVar.finishFragment();
            return;
        }
        if (i == 2) {
            tfcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
            TL_account.Password password = tfcVar.U;
            String M0 = (password == null || !password.has_password) ? jh6.M0(2131752553, null) : jh6.M0(2131752561, null);
            String M02 = jh6.M0(2131752560, null);
            String M03 = jh6.M0(2131754946, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.U = M0;
            ceVar.S = M02;
            alertDialog$Builder.j(M03, new cyb(this, (byte) 5));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            tfcVar.showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }
}
