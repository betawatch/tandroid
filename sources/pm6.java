// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;

    public /* synthetic */ pm6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                vm6Var.c(true);
                vm6Var.Q.L1(0, true, null, true);
                vm6Var.n();
                break;
            case 1:
                vm6Var.Q.u0.popup = false;
                vm6Var.h(null);
                break;
            case 2:
                io6 io6Var = vm6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                String M0 = fi6.M0(2131743754, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = fi6.M0(2131743535, "TosDecline");
                alertDialog$Builder.j(fi6.M0(2131744954, "SignUp"), new pm6(vm6Var, (byte) 3));
                alertDialog$Builder.g(fi6.M0(2131751563, "Decline"), new pm6(vm6Var, (byte) 4));
                io6Var.showDialog(deVar2);
                break;
            case 3:
                vm6Var.Q.u0.popup = false;
                vm6Var.h(null);
                break;
            default:
                vm6Var.c(true);
                vm6Var.Q.L1(0, true, null, true);
                break;
        }
    }
}
