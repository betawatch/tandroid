// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
