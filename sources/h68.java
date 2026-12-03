// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class h68 extends TwoStepVerificationActivity {
    public final /* synthetic */ f54 e0;

    public h68(f54 f54Var) {
        this.e0 = f54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        f54 f54Var = this.e0;
        if ((((vl4) f54Var.c) != null || ((q55) f54Var.d) != null) && !f54Var.b) {
            f54Var.f();
        }
        super.onFragmentDestroy();
    }
}
