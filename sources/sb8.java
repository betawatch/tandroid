// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class sb8 extends TwoStepVerificationActivity {
    public final /* synthetic */ i64 g0;

    public sb8(i64 i64Var) {
        this.g0 = i64Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        i64 i64Var = this.g0;
        if ((((s45) i64Var.d) != null || ((r95) i64Var.e) != null) && !i64Var.c) {
            i64Var.f();
        }
        super.onFragmentDestroy();
    }
}
