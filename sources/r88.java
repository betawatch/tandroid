// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r88 extends TimerTask {
    public final /* synthetic */ s88 a;

    public r88(s88 s88Var) {
        this.a = s88Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        s88 s88Var = this.a;
        if (s88Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        s88Var.E = (int) (s88Var.E - (currentTimeMillis - s88Var.G));
        s88Var.G = currentTimeMillis;
        bm.f3(new o28(this, (byte) 9));
    }
}
