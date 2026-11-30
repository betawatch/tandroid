// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj1 b;
    public final /* synthetic */ q5b c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public /* synthetic */ si1(kj1 kj1Var, q5b q5bVar, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = kj1Var;
        this.c = q5bVar;
        this.d = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        q5b q5bVar = this.c;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.A0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                break;
            case 1:
                kj1Var.G0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                break;
            default:
                kj1Var.G0.setLoading(false);
                q5bVar.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
