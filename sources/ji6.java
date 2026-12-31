// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl6 b;

    public /* synthetic */ ji6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.g0 = false;
                break;
            case 1:
                tl6Var.E0 = false;
                tl6Var.e2(true, true);
                break;
            case 2:
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing() && tl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    String M0 = rf6.M0(2131745599, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131745478, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new ni6(tl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
            default:
                tl6Var.finishFragment();
                break;
        }
    }
}
