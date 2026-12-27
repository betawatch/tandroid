// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu6 b;

    public /* synthetic */ kr6(vu6 vu6Var, byte b) {
        this.a = b;
        this.b = vu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vu6 vu6Var = this.b;
        switch (b) {
            case 0:
                vu6Var.g0 = false;
                break;
            case 1:
                vu6Var.E0 = false;
                vu6Var.e2(true, true);
                break;
            case 2:
                if (vu6Var.getParentActivity() != null && !vu6Var.getParentActivity().isFinishing() && vu6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vu6Var.getParentActivity());
                    String M0 = oo6.M0(2131745632, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131745511, null);
                    alertDialog$Builder.j(oo6.M0(2131747396, null), new mr6(vu6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                vu6Var.finishFragment();
                break;
        }
    }
}
