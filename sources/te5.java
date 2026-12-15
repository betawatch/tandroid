// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class te5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf5 b;

    public /* synthetic */ te5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                vf5Var.P3.h(null);
                bm.Y3(vf5Var.a4);
                vf5Var.b.requestLayout();
                break;
            default:
                vf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                vf5Var.P3.h(null);
                bm.Y3(vf5Var.a4);
                vf5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
