// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fl6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl6 b;

    public /* synthetic */ fl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new ka6(this, (byte) 12));
                break;
            default:
                if (this.b.U != null) {
                    pl.e3(new ka6(this, (byte) 13));
                    break;
                }
                break;
        }
    }
}
