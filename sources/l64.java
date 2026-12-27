// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l64 implements View.OnFocusChangeListener {
    public final /* synthetic */ i94 a;

    public l64(i94 i94Var) {
        this.a = i94Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = an.H0();
            i94 i94Var = this.a;
            i94Var.a1 = H0;
            c57.e0(i94Var.g1).P(i94Var.a1, false);
        }
    }
}
