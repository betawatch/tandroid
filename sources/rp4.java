// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp4 b;

    public /* synthetic */ rp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                View view = tp4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    sp4 sp4Var = tp4Var.s;
                    sp4Var.getClass();
                    System.currentTimeMillis();
                    sp4Var.c = false;
                    tp4Var.s.a();
                    break;
                }
                break;
            default:
                View view2 = tp4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    sp4 sp4Var2 = tp4Var.s;
                    sp4Var2.b = false;
                    sp4Var2.a();
                    break;
                }
                break;
        }
    }
}
