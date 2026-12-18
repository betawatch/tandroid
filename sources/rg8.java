// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rg8 extends TwoStepVerificationActivity {
    public final /* synthetic */ w84 g0;

    public rg8(w84 w84Var) {
        this.g0 = w84Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        w84 w84Var = this.g0;
        if ((((cp4) w84Var.d) != null || ((sc5) w84Var.e) != null) && !w84Var.c) {
            w84Var.f();
        }
        super.onFragmentDestroy();
    }
}
