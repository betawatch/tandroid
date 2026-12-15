// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class aa8 extends TwoStepVerificationActivity {
    public final /* synthetic */ d64 d0;

    public aa8(d64 d64Var) {
        this.d0 = d64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        d64 d64Var = this.d0;
        if ((((ll4) d64Var.c) != null || ((e85) d64Var.d) != null) && !d64Var.b) {
            d64Var.f();
        }
        super.onFragmentDestroy();
    }
}
