// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qm6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm6 b;

    public /* synthetic */ qm6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new l66(this, (byte) 16));
                break;
            default:
                if (this.b.U != null) {
                    bm.f3(new l66(this, (byte) 17));
                    break;
                }
                break;
        }
    }
}
