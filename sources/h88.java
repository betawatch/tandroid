// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h88 extends TimerTask {
    public final /* synthetic */ i88 a;

    public h88(i88 i88Var) {
        this.a = i88Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        i88 i88Var = this.a;
        if (i88Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        i88Var.E = (int) (i88Var.E - (currentTimeMillis - i88Var.G));
        i88Var.G = currentTimeMillis;
        am.f3(new w48(this, (byte) 7));
    }
}
