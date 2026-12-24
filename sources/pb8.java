// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class pb8 extends TwoStepVerificationActivity {
    public final /* synthetic */ b64 d0;

    public pb8(b64 b64Var) {
        this.d0 = b64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        b64 b64Var = this.d0;
        if ((((mn4) b64Var.c) != null || ((m85) b64Var.d) != null) && !b64Var.b) {
            b64Var.f();
        }
        super.onFragmentDestroy();
    }
}
