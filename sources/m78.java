// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m78 extends TimerTask {
    public final /* synthetic */ n78 a;

    public m78(n78 n78Var) {
        this.a = n78Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        n78 n78Var = this.a;
        if (n78Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        n78Var.E = (int) (n78Var.E - (currentTimeMillis - n78Var.G));
        n78Var.G = currentTimeMillis;
        ul.e3(new k58(this, (byte) 5));
    }
}
