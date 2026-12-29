// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn6 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn6 b;

    public /* synthetic */ qn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.c(true);
                xn6Var.U.a2(0, true, null, true);
                xn6Var.n();
                break;
            case 1:
                xn6Var.U.y0.popup = false;
                xn6Var.h(null);
                break;
            case 2:
                kp6 kp6Var = xn6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                String M0 = fj6.M0(2131743613, "TermsOfService");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = fj6.M0(2131743392, "TosDecline");
                alertDialog$Builder.j(fj6.M0(2131744843, "SignUp"), new qn6(xn6Var, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131751527, "Decline"), new qn6(xn6Var, (byte) 4));
                kp6Var.showDialog(zeVar2);
                break;
            case 3:
                xn6Var.U.y0.popup = false;
                xn6Var.h(null);
                break;
            default:
                xn6Var.c(true);
                xn6Var.U.a2(0, true, null, true);
                break;
        }
    }
}
