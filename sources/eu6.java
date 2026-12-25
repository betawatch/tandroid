// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eu6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;

    public /* synthetic */ eu6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new q46(this, (byte) 22));
                break;
            default:
                if (this.b.a0 != null) {
                    cn.g3(new q46(this, (byte) 23));
                    break;
                }
                break;
        }
    }
}
