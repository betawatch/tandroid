// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qe5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ qe5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.P3.h(null);
                bm.Y3(sf5Var.a4);
                sf5Var.b.requestLayout();
                break;
            default:
                sf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.P3.h(null);
                bm.Y3(sf5Var.a4);
                sf5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
