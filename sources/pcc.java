// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pcc extends d6 {
    public final /* synthetic */ scc a;

    public pcc(scc sccVar) {
        this.a = sccVar;
    }

    @Override // d6
    public final void b(int i) {
        xn5 xn5Var;
        scc sccVar = this.a;
        if (i == -1) {
            if (sccVar.H >= 0) {
                xn5Var = ((e) sccVar).parentLayout;
                if (xn5Var.getFragmentStack().size() == 1) {
                    sccVar.M0();
                    return;
                }
            }
            sccVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sccVar.getParentActivity());
            TL_account.Password password = sccVar.V;
            String M0 = (password == null || !password.has_password) ? ve6.M0(2131752551, null) : ve6.M0(2131752559, null);
            String M02 = ve6.M0(2131752558, null);
            String M03 = ve6.M0(2131754946, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new yxb(this, (byte) 4));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            sccVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, null);
            }
        }
    }
}
