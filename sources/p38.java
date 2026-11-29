// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class p38 extends TwoStepVerificationActivity {
    public final /* synthetic */ h44 e0;

    public p38(h44 h44Var) {
        this.e0 = h44Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        h44 h44Var = this.e0;
        if ((((qi4) h44Var.c) != null || ((y35) h44Var.d) != null) && !h44Var.b) {
            h44Var.f();
        }
        super.onFragmentDestroy();
    }
}
