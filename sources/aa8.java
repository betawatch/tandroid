// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class aa8 extends TwoStepVerificationActivity {
    public final /* synthetic */ h64 g0;

    public aa8(h64 h64Var) {
        this.g0 = h64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        h64 h64Var = this.g0;
        if ((((r45) h64Var.d) != null || ((q95) h64Var.e) != null) && !h64Var.c) {
            h64Var.f();
        }
        super.onFragmentDestroy();
    }
}
