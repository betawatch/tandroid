// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class se5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf5 b;

    public /* synthetic */ se5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                uf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                uf5Var.P3.h(null);
                bm.Y3(uf5Var.a4);
                uf5Var.b.requestLayout();
                break;
            default:
                uf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                uf5Var.P3.h(null);
                bm.Y3(uf5Var.a4);
                uf5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
