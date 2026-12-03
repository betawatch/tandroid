// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ac5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd5 b;

    public /* synthetic */ ac5(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.P3.h(null);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                break;
            default:
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.P3.h(null);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
