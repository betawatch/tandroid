// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ldc extends d6 {
    public final /* synthetic */ odc a;

    public ldc(odc odcVar) {
        this.a = odcVar;
    }

    @Override // d6
    public final void b(int i) {
        qo5 qo5Var;
        odc odcVar = this.a;
        if (i == -1) {
            if (odcVar.H >= 0) {
                qo5Var = ((e) odcVar).parentLayout;
                if (qo5Var.getFragmentStack().size() == 1) {
                    odcVar.N0();
                    return;
                }
            }
            odcVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(odcVar.getParentActivity());
            TL_account.Password password = odcVar.V;
            String M0 = (password == null || !password.has_password) ? of6.M0(2131752551, null) : of6.M0(2131752559, null);
            String M02 = of6.M0(2131752558, null);
            String M03 = of6.M0(2131754946, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = M0;
            pdVar.S = M02;
            alertDialog$Builder.j(M03, new dzb(this, (byte) 3));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            odcVar.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}
