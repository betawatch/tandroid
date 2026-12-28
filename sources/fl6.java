// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ fl6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.g0 = false;
                break;
            case 1:
                po6Var.E0 = false;
                po6Var.e2(true, true);
                break;
            case 2:
                if (po6Var.getParentActivity() != null && !po6Var.getParentActivity().isFinishing() && po6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                    String M0 = ki6.M0(2131745632, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = ki6.M0(2131745511, null);
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new jl6(po6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                po6Var.finishFragment();
                break;
        }
    }
}
