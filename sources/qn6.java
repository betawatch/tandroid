// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qn6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn6 b;

    public /* synthetic */ qn6(rn6 rn6Var, byte b) {
        this.a = b;
        this.b = rn6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new g76(this, (byte) 15));
                break;
            default:
                if (this.b.U != null) {
                    bm.f3(new g76(this, (byte) 16));
                    break;
                }
                break;
        }
    }
}
