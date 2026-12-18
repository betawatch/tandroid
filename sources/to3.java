// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo3 b;

    public /* synthetic */ to3(uo3 uo3Var, byte b) {
        this.a = b;
        this.b = uo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        uo3 uo3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = uo3Var.i0;
                Context context = uo3Var.getContext();
                i = ((e) bp3Var).currentAccount;
                bp3Var.showDialog(new ig6(3, i, null, context, bp3Var));
                break;
            default:
                bp3 bp3Var2 = uo3Var.i0;
                vn3 vn3Var = bp3Var2.Q0;
                if (vn3Var != null) {
                    vn3Var.dismiss();
                    bp3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}
