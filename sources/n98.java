// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class n98 extends TimerTask {
    public final /* synthetic */ o98 a;

    public n98(o98 o98Var) {
        this.a = o98Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        o98 o98Var = this.a;
        if (o98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        o98Var.E = (int) (o98Var.E - (currentTimeMillis - o98Var.G));
        o98Var.G = currentTimeMillis;
        bm.f3(new j38(this, (byte) 9));
    }
}
