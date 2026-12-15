// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io6 b;

    public /* synthetic */ al6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.d0 = false;
                break;
            case 1:
                io6Var.A0 = false;
                io6Var.P1(true, true);
                break;
            default:
                if (io6Var.getParentActivity() != null && !io6Var.getParentActivity().isFinishing() && io6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                    String M0 = fi6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131745589, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new cl6(io6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
