// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kqc extends d6 {
    public final /* synthetic */ mqc a;

    public kqc(mqc mqcVar) {
        this.a = mqcVar;
    }

    @Override // d6
    public final void b(int i) {
        aw5 aw5Var;
        mqc mqcVar = this.a;
        if (i == -1) {
            if (mqcVar.M >= 0) {
                aw5Var = ((e) mqcVar).parentLayout;
                if (aw5Var.getFragmentStack().size() == 1) {
                    mqcVar.P0();
                    return;
                }
            }
            mqcVar.finishFragment();
            return;
        }
        if (i == 2) {
            mqcVar.K0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
            TL_account.Password password = mqcVar.X;
            String M0 = (password == null || !password.has_password) ? on6.M0(2131752553, null) : on6.M0(2131752561, null);
            String M02 = on6.M0(2131752560, null);
            String M03 = on6.M0(2131754946, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.X = M0;
            eeVar.V = M02;
            alertDialog$Builder.j(M03, new t6c(this, (byte) 9));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            mqcVar.showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        }
    }
}
