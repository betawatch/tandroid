// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru0 b;
    public final /* synthetic */ TwoStepVerificationActivity c;

    public /* synthetic */ gu0(ru0 ru0Var, TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = ru0Var;
        this.c = twoStepVerificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.c;
        ru0 ru0Var = this.b;
        switch (b) {
            case 0:
                ru0Var.l0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                break;
            default:
                ru0Var.e0.setLoading(false);
                ru0Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }
}
