// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj1 b;

    public /* synthetic */ mi1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                hj1Var.getClass();
                lu2.u(null, 2131752218, m41.b0(hj1Var), R.raw.done, 36);
                break;
            default:
                hj1Var.Y0();
                break;
        }
    }
}
