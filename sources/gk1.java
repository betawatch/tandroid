// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk1 implements y5f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk1 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ gk1(zk1 zk1Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = zk1Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // y5f
    public final void f(p5c p5cVar) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                zk1Var.G(false, p5cVar, twoStepVerificationActivity);
                break;
            case 1:
                zk1Var.G(true, p5cVar, twoStepVerificationActivity);
                break;
            default:
                zk1Var.G(true, p5cVar, twoStepVerificationActivity);
                break;
        }
    }
}
