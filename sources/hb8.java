// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hb8 extends TimerTask {
    public final /* synthetic */ ib8 a;

    public hb8(ib8 ib8Var) {
        this.a = ib8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ib8 ib8Var = this.a;
        if (ib8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        ib8Var.H = (int) (ib8Var.H - (currentTimeMillis - ib8Var.J));
        ib8Var.J = currentTimeMillis;
        nm.h3(new kv7(this, (byte) 21));
    }
}
