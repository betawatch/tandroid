// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh6 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi6 b;

    public /* synthetic */ uh6(bi6 bi6Var, byte b) {
        this.a = b;
        this.b = bi6Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                bi6Var.c(true);
                bi6Var.U.a2(0, true, null, true);
                bi6Var.n();
                break;
            case 1:
                bi6Var.U.y0.popup = false;
                bi6Var.h(null);
                break;
            case 2:
                pj6 pj6Var = bi6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                String M0 = md6.M0(2131743549, "TermsOfService");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = md6.M0(2131743328, "TosDecline");
                alertDialog$Builder.j(md6.M0(2131744843, "SignUp"), new uh6(bi6Var, (byte) 3));
                alertDialog$Builder.g(md6.M0(2131751527, "Decline"), new uh6(bi6Var, (byte) 4));
                pj6Var.showDialog(bfVar2);
                break;
            case 3:
                bi6Var.U.y0.popup = false;
                bi6Var.h(null);
                break;
            default:
                bi6Var.c(true);
                bi6Var.U.a2(0, true, null, true);
                break;
        }
    }
}
