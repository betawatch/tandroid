// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi1 b;

    public /* synthetic */ ci1(xi1 xi1Var, byte b) {
        this.a = b;
        this.b = xi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi1 xi1Var = this.b;
        switch (b) {
            case 0:
                xi1Var.getClass();
                zt2.u(null, 2131752217, c41.b0(xi1Var), R.raw.done, 36);
                break;
            default:
                xi1Var.Y0();
                break;
        }
    }
}
