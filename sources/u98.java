// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u98 extends TwoStepVerificationActivity {
    public final /* synthetic */ a64 d0;

    public u98(a64 a64Var) {
        this.d0 = a64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a64 a64Var = this.d0;
        if ((((il4) a64Var.c) != null || ((z75) a64Var.d) != null) && !a64Var.b) {
            a64Var.f();
        }
        super.onFragmentDestroy();
    }
}
