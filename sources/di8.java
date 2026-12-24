// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class di8 extends TwoStepVerificationActivity {
    public final /* synthetic */ da4 g0;

    public di8(da4 da4Var) {
        this.g0 = da4Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        da4 da4Var = this.g0;
        if ((((rb5) da4Var.d) != null || ((be5) da4Var.e) != null) && !da4Var.c) {
            da4Var.f();
        }
        super.onFragmentDestroy();
    }
}
