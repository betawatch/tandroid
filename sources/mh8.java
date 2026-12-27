// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mh8 extends TimerTask {
    public final /* synthetic */ nh8 a;

    public mh8(nh8 nh8Var) {
        this.a = nh8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        nh8 nh8Var = this.a;
        if (nh8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        nh8Var.H = (int) (nh8Var.H - (currentTimeMillis - nh8Var.J));
        nh8Var.J = currentTimeMillis;
        an.h3(new s28(this, (byte) 17));
    }
}
