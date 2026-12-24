// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm3 b;

    public /* synthetic */ fm3(hm3 hm3Var, byte b) {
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
                om3Var.showDialog(new qb6(3, i, null, context, om3Var));
                break;
            default:
                om3 om3Var2 = hm3Var.f0;
                hl3 hl3Var = om3Var2.N0;
                if (hl3Var != null) {
                    hl3Var.dismiss();
                    om3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
