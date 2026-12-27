// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at6 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht6 b;

    public /* synthetic */ at6(ht6 ht6Var, byte b) {
        this.a = b;
        this.b = ht6Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ht6 ht6Var = this.b;
        switch (b) {
            case 0:
                ht6Var.c(true);
                ht6Var.U.a2(0, true, null, true);
                ht6Var.n();
                break;
            case 1:
                ht6Var.U.y0.popup = false;
                ht6Var.h(null);
                break;
            case 2:
                vu6 vu6Var = ht6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
                String M0 = oo6.M0(2131743647, "TermsOfService");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M0;
                dfVar2.X = oo6.M0(2131743426, "TosDecline");
                alertDialog$Builder.j(oo6.M0(2131744876, "SignUp"), new at6(ht6Var, (byte) 3));
                alertDialog$Builder.g(oo6.M0(2131751527, "Decline"), new at6(ht6Var, (byte) 4));
                vu6Var.showDialog(dfVar2);
                break;
            case 3:
                ht6Var.U.y0.popup = false;
                ht6Var.h(null);
                break;
            default:
                ht6Var.c(true);
                ht6Var.U.a2(0, true, null, true);
                break;
        }
    }
}
