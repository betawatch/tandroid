// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kae extends d6 {
    public final /* synthetic */ mae a;

    public kae(mae maeVar) {
        this.a = maeVar;
    }

    @Override // d6
    public final void b(int i) {
        ww5 ww5Var;
        mae maeVar = this.a;
        if (i == -1) {
            if (maeVar.M >= 0) {
                ww5Var = ((e) maeVar).parentLayout;
                if (ww5Var.getFragmentStack().size() == 1) {
                    maeVar.P0();
                    return;
                }
            }
            maeVar.finishFragment();
            return;
        }
        if (i == 2) {
            maeVar.K0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(maeVar.getParentActivity());
            TL_account.Password password = maeVar.X;
            String M0 = (password == null || !password.has_password) ? oo6.M0(2131752521, null) : oo6.M0(2131752529, null);
            String M02 = oo6.M0(2131752528, null);
            String M03 = oo6.M0(2131754946, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            dfVar.V = M02;
            alertDialog$Builder.j(M03, new tjd(this, (byte) 13));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            maeVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }
}
