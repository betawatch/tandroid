// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ul6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;

    public /* synthetic */ ul6(am6 am6Var, byte b) {
        this.a = b;
        this.b = am6Var;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        am6 am6Var = this.b;
        switch (b) {
            case 0:
                am6Var.c(true);
                am6Var.Q.K1(0, true, null, true);
                am6Var.n();
                break;
            case 1:
                am6Var.Q.u0.popup = false;
                am6Var.h(null);
                break;
            case 2:
                nn6 nn6Var = am6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                String M0 = kh6.M0(2131743784, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = kh6.M0(2131743565, "TosDecline");
                alertDialog$Builder.j(kh6.M0(2131744984, "SignUp"), new ul6(am6Var, (byte) 3));
                alertDialog$Builder.g(kh6.M0(2131751562, "Decline"), new ul6(am6Var, (byte) 4));
                nn6Var.showDialog(deVar2);
                break;
            case 3:
                am6Var.Q.u0.popup = false;
                am6Var.h(null);
                break;
            default:
                am6Var.c(true);
                am6Var.Q.K1(0, true, null, true);
                break;
        }
    }
}
