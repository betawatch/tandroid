// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b04 implements View.OnFocusChangeListener {
    public final /* synthetic */ a34 a;

    public b04(a34 a34Var) {
        this.a = a34Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = hl.G0();
            a34 a34Var = this.a;
            a34Var.X0 = G0;
            qu6.d0(a34Var.d1).O(a34Var.X0, false);
        }
    }
}
