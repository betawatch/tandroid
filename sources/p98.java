// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p98 extends TimerTask {
    public final /* synthetic */ q98 a;

    public p98(q98 q98Var) {
        this.a = q98Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        q98 q98Var = this.a;
        if (q98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        q98Var.H = (int) (q98Var.H - (currentTimeMillis - q98Var.J));
        q98Var.J = currentTimeMillis;
        nm.h3(new su7(this, (byte) 19));
    }
}
