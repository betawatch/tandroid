// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk1 b;
    public final /* synthetic */ p7b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ sj1(kk1 kk1Var, p7b p7bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kk1Var;
        this.c = p7bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        p7b p7bVar = this.c;
        kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                kk1Var.A0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                kk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                kk1Var.G0.setLoading(false);
                p7bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
