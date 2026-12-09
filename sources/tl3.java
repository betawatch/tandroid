// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul3 b;

    public /* synthetic */ tl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = ul3Var.e0;
                Context context = ul3Var.getContext();
                i = ((e) bm3Var).currentAccount;
                bm3Var.showDialog(new fa6(3, i, null, context, bm3Var));
                break;
            default:
                bm3 bm3Var2 = ul3Var.e0;
                vk3 vk3Var = bm3Var2.N0;
                if (vk3Var != null) {
                    vk3Var.dismiss();
                    bm3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
