// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm3 b;

    public /* synthetic */ rm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = sm3Var.i0;
                Context context = sm3Var.getContext();
                i = ((e) zm3Var).currentAccount;
                zm3Var.showDialog(new gb6(3, i, null, context, zm3Var));
                break;
            default:
                zm3 zm3Var2 = sm3Var.i0;
                vl3 vl3Var = zm3Var2.Q0;
                if (vl3Var != null) {
                    vl3Var.dismiss();
                    zm3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}
