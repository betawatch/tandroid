// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f38 extends TwoStepVerificationActivity {
    public final /* synthetic */ l34 e0;

    public f38(l34 l34Var) {
        this.e0 = l34Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        l34 l34Var = this.e0;
        if ((((lm4) l34Var.c) != null || ((d35) l34Var.d) != null) && !l34Var.b) {
            l34Var.f();
        }
        super.onFragmentDestroy();
    }
}
