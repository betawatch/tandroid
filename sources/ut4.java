// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ut4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt4 b;

    public /* synthetic */ ut4(wt4 wt4Var, byte b) {
        this.a = b;
        this.b = wt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wt4 wt4Var = this.b;
        switch (b) {
            case 0:
                View view = wt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    vt4 vt4Var = wt4Var.s;
                    vt4Var.getClass();
                    System.currentTimeMillis();
                    vt4Var.c = false;
                    wt4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = wt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    vt4 vt4Var2 = wt4Var.s;
                    vt4Var2.b = false;
                    vt4Var2.a();
                    break;
                }
                break;
        }
    }
}
