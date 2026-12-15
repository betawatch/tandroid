// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
            qy6.d0(p54Var.d1).O(p54Var.X0, false);
        }
    }
}
