// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rh8 extends TimerTask {
    public final /* synthetic */ sh8 a;

    public rh8(sh8 sh8Var) {
        this.a = sh8Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        sh8 sh8Var = this.a;
        if (sh8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        sh8Var.H = (int) (sh8Var.H - (currentTimeMillis - sh8Var.J));
        sh8Var.J = currentTimeMillis;
        cn.g3(new x28(this, (byte) 17));
    }
}
