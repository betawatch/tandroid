// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu6 b;

    public /* synthetic */ mr6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.g0 = false;
                break;
            case 1:
                xu6Var.E0 = false;
                xu6Var.e2(true, true);
                break;
            case 2:
                if (xu6Var.getParentActivity() != null && !xu6Var.getParentActivity().isFinishing() && xu6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                    String M0 = qo6.M0(2131745632, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131745511, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new or6(xu6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                xu6Var.finishFragment();
                break;
        }
    }
}
