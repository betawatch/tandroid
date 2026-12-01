// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk6 b;

    public /* synthetic */ ph6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                xk6Var.d0 = false;
                break;
            case 1:
                xk6Var.y0 = false;
                xk6Var.N1(true, true);
                break;
            default:
                if (xk6Var.getParentActivity() != null && !xk6Var.getParentActivity().isFinishing() && xk6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                    String M0 = ue6.M0(2131745788, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131745667, null);
                    alertDialog$Builder.j(ue6.M0(2131747548, null), new rh6(xk6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
