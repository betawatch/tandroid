// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class g58 extends TimerTask {
    public final /* synthetic */ h58 a;

    public g58(h58 h58Var) {
        this.a = h58Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        h58 h58Var = this.a;
        if (h58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        h58Var.E = (int) (h58Var.E - (currentTimeMillis - h58Var.G));
        h58Var.G = currentTimeMillis;
        gl.d3(new f58(this, (byte) 1));
    }
}
