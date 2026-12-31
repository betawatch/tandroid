// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d78 extends TwoStepVerificationActivity {
    public final /* synthetic */ k44 g0;

    public d78(k44 k44Var) {
        this.g0 = k44Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        k44 k44Var = this.g0;
        if ((((u65) k44Var.d) != null || ((x65) k44Var.e) != null) && !k44Var.c) {
            k44Var.f();
        }
        super.onFragmentDestroy();
    }
}
