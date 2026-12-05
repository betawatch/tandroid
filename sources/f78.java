// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f78 extends TimerTask {
    public final /* synthetic */ g78 a;

    public f78(g78 g78Var) {
        this.a = g78Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        g78 g78Var = this.a;
        if (g78Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        g78Var.E = (int) (g78Var.E - (currentTimeMillis - g78Var.G));
        g78Var.G = currentTimeMillis;
        pl.e3(new s58(this, (byte) 4));
    }
}
