// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;

    public /* synthetic */ dk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                yk1Var.getClass();
                yw2.v(null, 2131752184, b61.b0(yk1Var), R.raw.done, 36);
                break;
            default:
                yk1Var.g1();
                break;
        }
    }
}
