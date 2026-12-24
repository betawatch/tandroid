// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp6 b;

    public /* synthetic */ rl6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.d0 = false;
                break;
            case 1:
                cp6Var.B0 = false;
                cp6Var.X1(true, true);
                break;
            case 2:
                if (cp6Var.getParentActivity() != null && !cp6Var.getParentActivity().isFinishing() && cp6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                    String M0 = wi6.M0(2131745660, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131745539, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new tl6(cp6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                cp6Var.finishFragment();
                break;
        }
    }
}
