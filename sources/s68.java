// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s68 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t68 b;

    public /* synthetic */ s68(t68 t68Var, byte b) {
        this.a = b;
        this.b = t68Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new sr7(this, (byte) 17));
                break;
            default:
                t68 t68Var = this.b;
                if (t68Var.w != null) {
                    double currentTimeMillis = System.currentTimeMillis();
                    t68Var.H = (int) (t68Var.H - (currentTimeMillis - t68Var.J));
                    t68Var.J = currentTimeMillis;
                    pm.h3(new sr7(this, (byte) 18));
                    break;
                }
                break;
        }
    }
}
