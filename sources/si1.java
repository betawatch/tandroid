// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;
    public final /* synthetic */ k4b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ si1(kj1 kj1Var, k4b k4bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = k4bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        k4b k4bVar = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.A0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                kj1Var.G0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                kj1Var.G0.setLoading(false);
                k4bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
