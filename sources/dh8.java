// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dh8 extends TwoStepVerificationActivity {
    public final /* synthetic */ ba4 g0;

    public dh8(ba4 ba4Var) {
        this.g0 = ba4Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ba4 ba4Var = this.g0;
        if ((((w85) ba4Var.d) != null || ((xd5) ba4Var.e) != null) && !ba4Var.c) {
            ba4Var.f();
        }
        super.onFragmentDestroy();
    }
}
