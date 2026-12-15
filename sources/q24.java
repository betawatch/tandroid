// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q24 implements View.OnFocusChangeListener {
    public final /* synthetic */ p54 a;

    public q24(p54 p54Var) {
        this.a = p54Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            p54 p54Var = this.a;
            p54Var.X0 = G0;
            sy6.d0(p54Var.d1).O(p54Var.X0, false);
        }
    }
}
