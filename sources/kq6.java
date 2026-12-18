// default package

import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;

    public /* synthetic */ kq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.g0 = false;
                break;
            case 1:
                ut6Var.D0 = false;
                ut6Var.W1(true, true);
                break;
            default:
                if (ut6Var.getParentActivity() != null && !ut6Var.getParentActivity().isFinishing() && ut6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                    String M0 = on6.M0(2131745674, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131745553, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), new mq6(ut6Var, (byte) 1));
                    alertDialog$Builder.o();
                    break;
                }
                break;
        }
    }
}
