// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm3 b;

    public /* synthetic */ gm3(hm3 hm3Var, byte b) {
        this.a = b;
        this.b = hm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        hm3 hm3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = hm3Var.f0;
                Context context = hm3Var.getContext();
                i = ((e) om3Var).currentAccount;
                om3Var.showDialog(new cb6(3, i, null, context, om3Var));
                break;
            default:
                om3 om3Var2 = hm3Var.f0;
                il3 il3Var = om3Var2.N0;
                if (il3Var != null) {
                    il3Var.dismiss();
                    om3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
