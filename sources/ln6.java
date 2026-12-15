// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ln6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;

    public /* synthetic */ ln6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new d86(this, (byte) 15));
                break;
            default:
                if (this.b.U != null) {
                    bm.f3(new d86(this, (byte) 16));
                    break;
                }
                break;
        }
    }
}
