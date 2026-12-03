// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class h68 extends TwoStepVerificationActivity {
    public final /* synthetic */ g54 e0;

    public h68(g54 g54Var) {
        this.e0 = g54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        g54 g54Var = this.e0;
        if ((((vl4) g54Var.c) != null || ((r55) g54Var.d) != null) && !g54Var.b) {
            g54Var.f();
        }
        super.onFragmentDestroy();
    }
}
