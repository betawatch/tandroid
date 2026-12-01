// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e58 extends TimerTask {
    public final /* synthetic */ f58 a;

    public e58(f58 f58Var) {
        this.a = f58Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        f58 f58Var = this.a;
        if (f58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        f58Var.E = (int) (f58Var.E - (currentTimeMillis - f58Var.G));
        f58Var.G = currentTimeMillis;
        gl.d3(new gg7(this, (byte) 28));
    }
}
