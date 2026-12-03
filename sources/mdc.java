// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mdc extends d6 {
    public final /* synthetic */ pdc a;

    public mdc(pdc pdcVar) {
        this.a = pdcVar;
    }

    @Override // d6
    public final void b(int i) {
        so5 so5Var;
        pdc pdcVar = this.a;
        if (i == -1) {
            if (pdcVar.H >= 0) {
                so5Var = ((e) pdcVar).parentLayout;
                if (so5Var.getFragmentStack().size() == 1) {
                    pdcVar.N0();
                    return;
                }
            }
            pdcVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
            TL_account.Password password = pdcVar.V;
            String M0 = (password == null || !password.has_password) ? qf6.M0(2131752551, null) : qf6.M0(2131752559, null);
            String M02 = qf6.M0(2131752558, null);
            String M03 = qf6.M0(2131754946, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.U = M0;
            qdVar.S = M02;
            alertDialog$Builder.j(M03, new dzb(this, (byte) 3));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            pdcVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}
