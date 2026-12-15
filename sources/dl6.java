// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo6 b;

    public /* synthetic */ dl6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.d0 = false;
                break;
            case 1:
                lo6Var.A0 = false;
                lo6Var.P1(true, true);
                break;
            default:
                if (lo6Var.getParentActivity() != null && !lo6Var.getParentActivity().isFinishing() && lo6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                    String M0 = ii6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ii6.M0(2131745589, null);
                    alertDialog$Builder.j(ii6.M0(2131747473, null), new fl6(lo6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
