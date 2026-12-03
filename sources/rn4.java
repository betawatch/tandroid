// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn4 b;

    public /* synthetic */ rn4(tn4 tn4Var, byte b) {
        this.a = b;
        this.b = tn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn4 tn4Var = this.b;
        switch (b) {
            case 0:
                View view = tn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    sn4 sn4Var = tn4Var.s;
                    sn4Var.getClass();
                    System.currentTimeMillis();
                    sn4Var.c = false;
                    tn4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = tn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    sn4 sn4Var2 = tn4Var.s;
                    sn4Var2.b = false;
                    sn4Var2.a();
                    break;
                }
                break;
        }
    }
}
