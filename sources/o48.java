// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o48 extends TwoStepVerificationActivity {
    public final /* synthetic */ s24 g0;

    public o48(s24 s24Var) {
        this.g0 = s24Var;
    }

    @Override // org.telegram.ui.TwoStepVerificationActivity, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        s24 s24Var = this.g0;
        if ((((c55) s24Var.d) != null || ((a55) s24Var.e) != null) && !s24Var.c) {
            s24Var.f();
        }
        super.onFragmentDestroy();
    }
}
