// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class khc extends d6 {
    public final /* synthetic */ mhc a;

    public khc(mhc mhcVar) {
        this.a = mhcVar;
    }

    @Override // d6
    public final void b(int i) {
        dr5 dr5Var;
        mhc mhcVar = this.a;
        if (i == -1) {
            if (mhcVar.J >= 0) {
                dr5Var = ((e) mhcVar).parentLayout;
                if (dr5Var.getFragmentStack().size() == 1) {
                    mhcVar.I0();
                    return;
                }
            }
            mhcVar.finishFragment();
            return;
        }
        if (i == 2) {
            mhcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mhcVar.getParentActivity());
            TL_account.Password password = mhcVar.U;
            String M0 = (password == null || !password.has_password) ? fi6.M0(2131752553, null) : fi6.M0(2131752561, null);
            String M02 = fi6.M0(2131752560, null);
            String M03 = fi6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new v2c(this, (byte) 4));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            mhcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }
}
