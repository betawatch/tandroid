// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q64 implements View.OnFocusChangeListener {
    public final /* synthetic */ n94 a;

    public q64(n94 n94Var) {
        this.a = n94Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = cn.H0();
            n94 n94Var = this.a;
            n94Var.a1 = H0;
            i57.e0(n94Var.g1).P(n94Var.a1, false);
        }
    }
}
