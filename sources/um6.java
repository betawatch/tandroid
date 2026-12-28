// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um6 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn6 b;

    public /* synthetic */ um6(bn6 bn6Var, byte b) {
        this.a = b;
        this.b = bn6Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        bn6 bn6Var = this.b;
        switch (b) {
            case 0:
                bn6Var.c(true);
                bn6Var.U.a2(0, true, null, true);
                bn6Var.n();
                break;
            case 1:
                bn6Var.U.y0.popup = false;
                bn6Var.h(null);
                break;
            case 2:
                po6 po6Var = bn6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                String M0 = ki6.M0(2131743647, "TermsOfService");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = ki6.M0(2131743426, "TosDecline");
                alertDialog$Builder.j(ki6.M0(2131744876, "SignUp"), new um6(bn6Var, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131751527, "Decline"), new um6(bn6Var, (byte) 4));
                po6Var.showDialog(zeVar2);
                break;
            case 3:
                bn6Var.U.y0.popup = false;
                bn6Var.h(null);
                break;
            default:
                bn6Var.c(true);
                bn6Var.U.a2(0, true, null, true);
                break;
        }
    }
}
