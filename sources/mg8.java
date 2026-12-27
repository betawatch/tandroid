// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mg8 extends TimerTask {
    public final /* synthetic */ ng8 a;

    public mg8(ng8 ng8Var) {
        this.a = ng8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ng8 ng8Var = this.a;
        if (ng8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        ng8Var.H = (int) (ng8Var.H - (currentTimeMillis - ng8Var.J));
        ng8Var.J = currentTimeMillis;
        an.h3(new e28(this, (byte) 17));
    }
}
