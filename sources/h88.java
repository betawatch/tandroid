// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h88 implements kw7, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g98 b;

    public /* synthetic */ h88(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 1:
                g98Var.finishFragment();
                break;
            default:
                g98Var.B0();
                break;
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        g98 g98Var = this.b;
        g98Var.c0 = I0;
        p88 p88Var = g98Var.h.b;
        int i = I0.a;
        int paddingTop = p88Var.getPaddingTop();
        eu5 eu5Var = g98Var.c0;
        p88Var.setPadding(i, paddingTop, eu5Var.c, ol.M(72.0f) + eu5Var.d);
        p88 p88Var2 = g98Var.n.b;
        int i2 = g98Var.c0.a;
        int paddingTop2 = p88Var2.getPaddingTop();
        eu5 eu5Var2 = g98Var.c0;
        p88Var2.setPadding(i2, paddingTop2, eu5Var2.c, ol.M(72.0f) + eu5Var2.d);
        FrameLayout frameLayout = g98Var.Q;
        eu5 eu5Var3 = g98Var.c0;
        frameLayout.setPadding(eu5Var3.a, 0, eu5Var3.c, eu5Var3.d);
        return d9d.b;
    }
}
