// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dac extends d6 {
    public final /* synthetic */ gac a;

    public dac(gac gacVar) {
        this.a = gacVar;
    }

    @Override // d6
    public final void b(int i) {
        vl5 vl5Var;
        gac gacVar = this.a;
        if (i == -1) {
            if (gacVar.H >= 0) {
                vl5Var = ((e) gacVar).parentLayout;
                if (vl5Var.getFragmentStack().size() == 1) {
                    gacVar.M0();
                    return;
                }
            }
            gacVar.finishFragment();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
            TL_account.Password password = gacVar.V;
            String M0 = (password == null || !password.has_password) ? sc6.M0(2131752551, null) : sc6.M0(2131752559, null);
            String M02 = sc6.M0(2131752558, null);
            String M03 = sc6.M0(2131754946, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new lvb(this, (byte) 4));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            gacVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }
}
