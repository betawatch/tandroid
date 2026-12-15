// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p24 implements View.OnFocusChangeListener {
    public final /* synthetic */ o54 a;

    public p24(o54 o54Var) {
        this.a = o54Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            o54 o54Var = this.a;
            o54Var.X0 = G0;
            py6.d0(o54Var.d1).O(o54Var.X0, false);
        }
    }
}
