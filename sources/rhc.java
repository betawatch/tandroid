// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rhc extends d6 {
    public final /* synthetic */ thc a;

    public rhc(thc thcVar) {
        this.a = thcVar;
    }

    @Override // d6
    public final void b(int i) {
        fr5 fr5Var;
        thc thcVar = this.a;
        if (i == -1) {
            if (thcVar.J >= 0) {
                fr5Var = ((e) thcVar).parentLayout;
                if (fr5Var.getFragmentStack().size() == 1) {
                    thcVar.I0();
                    return;
                }
            }
            thcVar.finishFragment();
            return;
        }
        if (i == 2) {
            thcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
            TL_account.Password password = thcVar.U;
            String M0 = (password == null || !password.has_password) ? hi6.M0(2131752553, null) : hi6.M0(2131752561, null);
            String M02 = hi6.M0(2131752560, null);
            String M03 = hi6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new d3c(this, (byte) 4));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            thcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        }
    }
}
