// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
