// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f95 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha5 b;

    public /* synthetic */ f95(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                ha5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.T3.h(null);
                gl.W3(ha5Var.e4);
                ha5Var.b.requestLayout();
                break;
            default:
                ha5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.T3.h(null);
                gl.W3(ha5Var.e4);
                ha5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
