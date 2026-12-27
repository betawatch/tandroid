// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bu6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;

    public /* synthetic */ bu6(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new m46(this, (byte) 20));
                break;
            default:
                if (this.b.a0 != null) {
                    an.h3(new m46(this, (byte) 21));
                    break;
                }
                break;
        }
    }
}
