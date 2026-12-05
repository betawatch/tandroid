// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class q78 extends TwoStepVerificationActivity {
    public final /* synthetic */ g54 e0;

    public q78(g54 g54Var) {
        this.e0 = g54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        g54 g54Var = this.e0;
        if ((((qk4) g54Var.c) != null || ((z55) g54Var.d) != null) && !g54Var.b) {
            g54Var.f();
        }
        super.onFragmentDestroy();
    }
}
