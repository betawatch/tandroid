// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gg8 extends TimerTask {
    public final /* synthetic */ hg8 a;

    public gg8(hg8 hg8Var) {
        this.a = hg8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        hg8 hg8Var = this.a;
        if (hg8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        hg8Var.H = (int) (hg8Var.H - (currentTimeMillis - hg8Var.J));
        hg8Var.J = currentTimeMillis;
        cm.f3(new p88(this, (byte) 11));
    }
}
