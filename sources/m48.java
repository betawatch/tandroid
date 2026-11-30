// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class m48 extends TwoStepVerificationActivity {
    public final /* synthetic */ o34 e0;

    public m48(o34 o34Var) {
        this.e0 = o34Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        o34 o34Var = this.e0;
        if ((((qm4) o34Var.c) != null || ((y35) o34Var.d) != null) && !o34Var.b) {
            o34Var.f();
        }
        super.onFragmentDestroy();
    }
}
