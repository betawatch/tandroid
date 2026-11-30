// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u28 extends TimerTask {
    public final /* synthetic */ v28 a;

    public u28(v28 v28Var) {
        this.a = v28Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        v28 v28Var = this.a;
        if (v28Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        v28Var.E = (int) (v28Var.E - (currentTimeMillis - v28Var.G));
        v28Var.G = currentTimeMillis;
        gl.d3(new vi7(this, (byte) 26));
    }
}
