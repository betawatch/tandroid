// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jkc extends d6 {
    public final /* synthetic */ lkc a;

    public jkc(lkc lkcVar) {
        this.a = lkcVar;
    }

    @Override // d6
    public final void b(int i) {
        tr5 tr5Var;
        lkc lkcVar = this.a;
        if (i == -1) {
            if (lkcVar.J >= 0) {
                tr5Var = ((e) lkcVar).parentLayout;
                if (tr5Var.getFragmentStack().size() == 1) {
                    lkcVar.I0();
                    return;
                }
            }
            lkcVar.finishFragment();
            return;
        }
        if (i == 2) {
            lkcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
            TL_account.Password password = lkcVar.U;
            String M0 = (password == null || !password.has_password) ? wi6.M0(2131752553, null) : wi6.M0(2131752561, null);
            String M02 = wi6.M0(2131752560, null);
            String M03 = wi6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new ztb(this, (byte) 9));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            lkcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        }
    }
}
