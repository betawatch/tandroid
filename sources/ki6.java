// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl6 b;

    public /* synthetic */ ki6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                sl6Var.d0 = false;
                break;
            case 1:
                sl6Var.y0 = false;
                sl6Var.N1(true, true);
                break;
            default:
                if (sl6Var.getParentActivity() != null && !sl6Var.getParentActivity().isFinishing() && sl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                    String M0 = pf6.M0(2131745785, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131745664, null);
                    alertDialog$Builder.j(pf6.M0(2131747545, null), new mi6(sl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
