// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        q98Var.E = (int) (q98Var.E - (currentTimeMillis - q98Var.G));
        q98Var.G = currentTimeMillis;
        bm.f3(new j28(this, (byte) 10));
    }
}
