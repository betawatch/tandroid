// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv6 b;

    public /* synthetic */ qr6(bv6 bv6Var, byte b) {
        this.a = b;
        this.b = bv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                bv6Var.g0 = false;
                break;
            case 1:
                bv6Var.E0 = false;
                bv6Var.e2(true, true);
                break;
            case 2:
                if (bv6Var.getParentActivity() != null && !bv6Var.getParentActivity().isFinishing() && bv6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                    String M0 = uo6.M0(2131745632, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = uo6.M0(2131745511, null);
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new sr6(bv6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                bv6Var.finishFragment();
                break;
        }
    }
}
