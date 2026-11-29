// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk3 b;

    public /* synthetic */ sk3(uk3 uk3Var, byte b) {
        this.a = b;
        this.b = uk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        uk3 uk3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = uk3Var.u0;
                Context context = uk3Var.getContext();
                i = ((e) bl3Var).currentAccount;
                bl3Var.showDialog(new j66(3, i, null, context, bl3Var));
                break;
            default:
                bl3 bl3Var2 = uk3Var.u0;
                uj3 uj3Var = bl3Var2.N0;
                if (uj3Var != null) {
                    uj3Var.dismiss();
                    bl3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
