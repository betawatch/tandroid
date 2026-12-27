// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp3 b;

    public /* synthetic */ qp3(rp3 rp3Var, byte b) {
        this.a = b;
        this.b = rp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        rp3 rp3Var = this.b;
        switch (b) {
            case 0:
                yp3 yp3Var = rp3Var.i0;
                Context context = rp3Var.getContext();
                i = ((e) yp3Var).currentAccount;
                yp3Var.showDialog(new ih6(3, i, null, context, yp3Var));
                break;
            default:
                yp3 yp3Var2 = rp3Var.i0;
                so3 so3Var = yp3Var2.Q0;
                if (so3Var != null) {
                    so3Var.dismiss();
                    yp3Var2.Q0 = null;
                    break;
                }
                break;
        }
    }
}
