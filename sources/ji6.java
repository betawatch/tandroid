// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl6 b;

    public /* synthetic */ ji6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.d0 = false;
                break;
            case 1:
                rl6Var.y0 = false;
                rl6Var.N1(true, true);
                break;
            default:
                if (rl6Var.getParentActivity() != null && !rl6Var.getParentActivity().isFinishing() && rl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                    String M0 = of6.M0(2131745785, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131745664, null);
                    alertDialog$Builder.j(of6.M0(2131747545, null), new li6(rl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
