// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj6 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;

    public /* synthetic */ dj6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.c(true);
                jj6Var.Q.J1(0, true, null, true);
                jj6Var.n();
                break;
            case 1:
                jj6Var.Q.s0.popup = false;
                jj6Var.h(null);
                break;
            case 2:
                xk6 xk6Var = jj6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                String M0 = ue6.M0(2131743838, "TermsOfService");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M0;
                hdVar2.U = ue6.M0(2131743619, "TosDecline");
                alertDialog$Builder.j(ue6.M0(2131745035, "SignUp"), new dj6(jj6Var, (byte) 3));
                alertDialog$Builder.g(ue6.M0(2131751561, "Decline"), new dj6(jj6Var, (byte) 4));
                xk6Var.showDialog(hdVar2);
                break;
            case 3:
                jj6Var.Q.s0.popup = false;
                jj6Var.h(null);
                break;
            default:
                jj6Var.c(true);
                jj6Var.Q.J1(0, true, null, true);
                break;
        }
    }
}
