// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko6 b;

    public /* synthetic */ cl6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.d0 = false;
                break;
            case 1:
                ko6Var.A0 = false;
                ko6Var.P1(true, true);
                break;
            default:
                if (ko6Var.getParentActivity() != null && !ko6Var.getParentActivity().isFinishing() && ko6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                    String M0 = hi6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131745589, null);
                    alertDialog$Builder.j(hi6.M0(2131747473, null), new el6(ko6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
