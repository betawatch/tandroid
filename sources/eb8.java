// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eb8 extends TimerTask {
    public final /* synthetic */ fb8 a;

    public eb8(fb8 fb8Var) {
        this.a = fb8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        fb8 fb8Var = this.a;
        if (fb8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        fb8Var.E = (int) (fb8Var.E - (currentTimeMillis - fb8Var.G));
        fb8Var.G = currentTimeMillis;
        bm.g3(new a58(this, (byte) 9));
    }
}
