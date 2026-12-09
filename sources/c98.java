// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c98 extends TwoStepVerificationActivity {
    public final /* synthetic */ o54 e0;

    public c98(o54 o54Var) {
        this.e0 = o54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        o54 o54Var = this.e0;
        if ((((ok4) o54Var.c) != null || ((j75) o54Var.d) != null) && !o54Var.b) {
            o54Var.f();
        }
        super.onFragmentDestroy();
    }
}
