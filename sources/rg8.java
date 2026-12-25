// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rg8 extends TimerTask {
    public final /* synthetic */ sg8 a;

    public rg8(sg8 sg8Var) {
        this.a = sg8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        sg8 sg8Var = this.a;
        if (sg8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        sg8Var.H = (int) (sg8Var.H - (currentTimeMillis - sg8Var.J));
        sg8Var.J = currentTimeMillis;
        cn.g3(new p18(this, (byte) 19));
    }
}
