// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b48 extends TimerTask {
    public final /* synthetic */ c48 a;

    public b48(c48 c48Var) {
        this.a = c48Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        c48 c48Var = this.a;
        if (c48Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        c48Var.E = (int) (c48Var.E - (currentTimeMillis - c48Var.G));
        c48Var.G = currentTimeMillis;
        hl.d3(new qg7(this, (byte) 27));
    }
}
