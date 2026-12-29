// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk1 b;
    public final /* synthetic */ sbb c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ hk1(zk1 zk1Var, sbb sbbVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zk1Var;
        this.c = sbbVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        sbb sbbVar = this.c;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                zk1Var.D0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                zk1Var.J0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                zk1Var.J0.setLoading(false);
                sbbVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
