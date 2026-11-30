// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ja5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb5 b;

    public /* synthetic */ ja5(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                lb5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.T3.h(null);
                hl.W3(lb5Var.e4);
                lb5Var.b.requestLayout();
                break;
            default:
                lb5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.T3.h(null);
                hl.W3(lb5Var.e4);
                lb5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
