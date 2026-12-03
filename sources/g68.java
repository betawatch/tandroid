// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g68 extends TwoStepVerificationActivity {
    public final /* synthetic */ f54 e0;

    public g68(f54 f54Var) {
        this.e0 = f54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f54 f54Var = this.e0;
        if ((((ul4) f54Var.c) != null || ((p55) f54Var.d) != null) && !f54Var.b) {
            f54Var.f();
        }
        super.onFragmentDestroy();
    }
}
