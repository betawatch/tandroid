// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s88 extends TwoStepVerificationActivity {
    public final /* synthetic */ m54 d0;

    public s88(m54 m54Var) {
        this.d0 = m54Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        m54 m54Var = this.d0;
        if ((((wk4) m54Var.c) != null || ((j75) m54Var.d) != null) && !m54Var.b) {
            m54Var.f();
        }
        super.onFragmentDestroy();
    }
}
