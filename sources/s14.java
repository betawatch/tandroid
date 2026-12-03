// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s14 implements View.OnFocusChangeListener {
    public final /* synthetic */ r44 a;

    public s14(r44 r44Var) {
        this.a = r44Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = ol.G0();
            r44 r44Var = this.a;
            r44Var.X0 = G0;
            gw6.d0(r44Var.d1).O(r44Var.X0, false);
        }
    }
}
