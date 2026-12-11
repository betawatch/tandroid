// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl3 b;

    public /* synthetic */ sl3(tl3 tl3Var, byte b) {
        this.a = b;
        this.b = tl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        tl3 tl3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = tl3Var.e0;
                Context context = tl3Var.getContext();
                i = ((e) am3Var).currentAccount;
                am3Var.showDialog(new da6(3, i, null, context, am3Var));
                break;
            default:
                am3 am3Var2 = tl3Var.e0;
                uk3 uk3Var = am3Var2.N0;
                if (uk3Var != null) {
                    uk3Var.dismiss();
                    am3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
