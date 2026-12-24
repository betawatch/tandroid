// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p24 implements View.OnFocusChangeListener {
    public final /* synthetic */ n54 a;

    public p24(n54 n54Var) {
        this.a = n54Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = bm.H0();
            n54 n54Var = this.a;
            n54Var.X0 = H0;
            uz6.e0(n54Var.d1).P(n54Var.X0, false);
        }
    }
}
