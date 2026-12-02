// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
