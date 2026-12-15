// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j98 extends TimerTask {
    public final /* synthetic */ k98 a;

    public j98(k98 k98Var) {
        this.a = k98Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        k98 k98Var = this.a;
        if (k98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        k98Var.E = (int) (k98Var.E - (currentTimeMillis - k98Var.G));
        k98Var.G = currentTimeMillis;
        bm.f3(new e38(this, (byte) 9));
    }
}
