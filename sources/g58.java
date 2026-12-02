// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
