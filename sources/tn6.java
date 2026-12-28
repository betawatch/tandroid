// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tn6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;

    public /* synthetic */ tn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new xy5(this, (byte) 22));
                break;
            default:
                if (this.b.a0 != null) {
                    nm.h3(new xy5(this, (byte) 23));
                    break;
                }
                break;
        }
    }
}
