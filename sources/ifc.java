// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ifc extends d6 {
    public final /* synthetic */ lfc a;

    public ifc(lfc lfcVar) {
        this.a = lfcVar;
    }

    @Override // d6
    public final void b(int i) {
        fp5 fp5Var;
        lfc lfcVar = this.a;
        if (i == -1) {
            if (lfcVar.H >= 0) {
                fp5Var = ((e) lfcVar).parentLayout;
                if (fp5Var.getFragmentStack().size() == 1) {
                    lfcVar.N0();
                    return;
                }
            }
            lfcVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lfcVar.getParentActivity());
            TL_account.Password password = lfcVar.V;
            String M0 = (password == null || !password.has_password) ? fg6.M0(2131752552, null) : fg6.M0(2131752560, null);
            String M02 = fg6.M0(2131752559, null);
            String M03 = fg6.M0(2131754946, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = M0;
            wdVar.S = M02;
            alertDialog$Builder.j(M03, new a1c(this, (byte) 3));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            lfcVar.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }
}
