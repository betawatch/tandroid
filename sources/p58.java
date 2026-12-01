// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class p58 extends TwoStepVerificationActivity {
    public final /* synthetic */ l44 e0;

    public p58(l44 l44Var) {
        this.e0 = l44Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        l44 l44Var = this.e0;
        if ((((ql4) l44Var.c) != null || ((w45) l44Var.d) != null) && !l44Var.b) {
            l44Var.f();
        }
        super.onFragmentDestroy();
    }
}
