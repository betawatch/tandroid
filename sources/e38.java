// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e38 extends TimerTask {
    public final /* synthetic */ f38 a;

    public e38(f38 f38Var) {
        this.a = f38Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        f38 f38Var = this.a;
        if (f38Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        f38Var.E = (int) (f38Var.E - (currentTimeMillis - f38Var.G));
        f38Var.G = currentTimeMillis;
        hm.c3(new c97(this, (byte) 28));
    }
}
