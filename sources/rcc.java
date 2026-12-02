// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rcc extends d6 {
    public final /* synthetic */ ucc a;

    public rcc(ucc uccVar) {
        this.a = uccVar;
    }

    @Override // d6
    public final void b(int i) {
        wn5 wn5Var;
        ucc uccVar = this.a;
        if (i == -1) {
            if (uccVar.H >= 0) {
                wn5Var = ((e) uccVar).parentLayout;
                if (wn5Var.getFragmentStack().size() == 1) {
                    uccVar.N0();
                    return;
                }
            }
            uccVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
            TL_account.Password password = uccVar.V;
            String M0 = (password == null || !password.has_password) ? ue6.M0(2131752551, null) : ue6.M0(2131752559, null);
            String M02 = ue6.M0(2131752558, null);
            String M03 = ue6.M0(2131754946, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new lyb(this, (byte) 3));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            uccVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        }
    }
}
