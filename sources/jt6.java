// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt6 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt6 b;

    public /* synthetic */ jt6(qt6 qt6Var, byte b) {
        this.a = b;
        this.b = qt6Var;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        qt6 qt6Var = this.b;
        switch (b) {
            case 0:
                qt6Var.c(true);
                qt6Var.U.a2(0, true, null, true);
                qt6Var.n();
                break;
            case 1:
                qt6Var.U.y0.popup = false;
                qt6Var.h(null);
                break;
            case 2:
                ev6 ev6Var = qt6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                String M0 = xo6.M0(2131743644, "TermsOfService");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M0;
                efVar2.X = xo6.M0(2131743423, "TosDecline");
                alertDialog$Builder.j(xo6.M0(2131744873, "SignUp"), new jt6(qt6Var, (byte) 3));
                alertDialog$Builder.g(xo6.M0(2131751527, "Decline"), new jt6(qt6Var, (byte) 4));
                ev6Var.showDialog(efVar2);
                break;
            case 3:
                qt6Var.U.y0.popup = false;
                qt6Var.h(null);
                break;
            default:
                qt6Var.c(true);
                qt6Var.U.a2(0, true, null, true);
                break;
        }
    }
}
