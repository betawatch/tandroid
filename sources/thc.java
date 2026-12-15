// default package

import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class thc extends d6 {
    public final /* synthetic */ vhc a;

    public thc(vhc vhcVar) {
        this.a = vhcVar;
    }

    @Override // d6
    public final void b(int i) {
        gr5 gr5Var;
        vhc vhcVar = this.a;
        if (i == -1) {
            if (vhcVar.J >= 0) {
                gr5Var = ((e) vhcVar).parentLayout;
                if (gr5Var.getFragmentStack().size() == 1) {
                    vhcVar.I0();
                    return;
                }
            }
            vhcVar.finishFragment();
            return;
        }
        if (i == 2) {
            vhcVar.D0();
            return;
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
            TL_account.Password password = vhcVar.U;
            String M0 = (password == null || !password.has_password) ? ii6.M0(2131752553, null) : ii6.M0(2131752561, null);
            String M02 = ii6.M0(2131752560, null);
            String M03 = ii6.M0(2131754946, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new f3c(this, (byte) 4));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            vhcVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
            }
        }
    }
}
