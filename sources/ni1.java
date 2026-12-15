// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ ni1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                ij1Var.getClass();
                zu2.u(null, 2131752219, m41.b0(ij1Var), R.raw.done, 36);
                break;
            default:
                ij1Var.Z0();
                break;
        }
    }
}
