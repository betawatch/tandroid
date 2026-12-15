// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m98 extends TimerTask {
    public final /* synthetic */ n98 a;

    public m98(n98 n98Var) {
        this.a = n98Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        n98 n98Var = this.a;
        if (n98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        n98Var.E = (int) (n98Var.E - (currentTimeMillis - n98Var.G));
        n98Var.G = currentTimeMillis;
        bm.f3(new i38(this, (byte) 9));
    }
}
