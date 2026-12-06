// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql3 b;

    public /* synthetic */ pl3(ql3 ql3Var, byte b) {
        this.a = b;
        this.b = ql3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ql3 ql3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = ql3Var.e0;
                Context context = ql3Var.getContext();
                i = ((e) xl3Var).currentAccount;
                xl3Var.showDialog(new z86(3, i, null, context, xl3Var));
                break;
            default:
                xl3 xl3Var2 = ql3Var.e0;
                rk3 rk3Var = xl3Var2.N0;
                if (rk3Var != null) {
                    rk3Var.dismiss();
                    xl3Var2.N0 = null;
                    break;
                }
                break;
        }
    }
}
