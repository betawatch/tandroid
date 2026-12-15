// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nn6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;

    public /* synthetic */ nn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new f86(this, (byte) 14));
                break;
            default:
                if (this.b.U != null) {
                    bm.f3(new f86(this, (byte) 15));
                    break;
                }
                break;
        }
    }
}
