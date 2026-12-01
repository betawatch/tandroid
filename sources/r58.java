// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class r58 extends TwoStepVerificationActivity {
    public final /* synthetic */ k44 e0;

    public r58(k44 k44Var) {
        this.e0 = k44Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        k44 k44Var = this.e0;
        if ((((lj4) k44Var.c) != null || ((v45) k44Var.d) != null) && !k44Var.b) {
            k44Var.f();
        }
        super.onFragmentDestroy();
    }
}
