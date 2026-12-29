// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oo6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ oo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new yy5(this, (byte) 24));
                break;
            default:
                if (this.b.a0 != null) {
                    nm.h3(new yy5(this, (byte) 25));
                    break;
                }
                break;
        }
    }
}
