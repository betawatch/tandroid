// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kl3 b;

    public /* synthetic */ jl3(kl3 kl3Var, byte b) {
        this.a = b;
        this.b = kl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        kl3 kl3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = kl3Var.y0;
                Context context = kl3Var.getContext();
                i = ((e) rl3Var).currentAccount;
                rl3Var.showDialog(new i86(3, i, null, context, rl3Var));
                break;
            default:
                rl3 rl3Var2 = kl3Var.y0;
                lk3 lk3Var = rl3Var2.N0;
                if (lk3Var != null) {
                    lk3Var.dismiss();
                    rl3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
