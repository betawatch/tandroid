// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pm6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;

    public /* synthetic */ pm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new s76(this, (byte) 14));
                break;
            default:
                if (this.b.U != null) {
                    am.f3(new s76(this, (byte) 15));
                    break;
                }
                break;
        }
    }
}
