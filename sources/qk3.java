// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk3 b;

    public /* synthetic */ qk3(rk3 rk3Var, byte b) {
        this.a = b;
        this.b = rk3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = rk3Var.u0;
                Context context = rk3Var.getContext();
                i = ((e) yk3Var).currentAccount;
                yk3Var.showDialog(new o76(3, i, null, context, yk3Var));
                break;
            default:
                yk3 yk3Var2 = rk3Var.u0;
                sj3 sj3Var = yk3Var2.N0;
                if (sj3Var != null) {
                    sj3Var.dismiss();
                    yk3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
