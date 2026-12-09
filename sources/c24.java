// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c24 implements View.OnFocusChangeListener {
    public final /* synthetic */ a54 a;

    public c24(a54 a54Var) {
        this.a = a54Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            a54 a54Var = this.a;
            a54Var.X0 = G0;
            dy6.d0(a54Var.d1).O(a54Var.X0, false);
        }
    }
}
