// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class of5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ of5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.S3.h(null);
                nm.a4(mg5Var.d4);
                mg5Var.b.requestLayout();
                break;
            default:
                mg5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.S3.h(null);
                nm.a4(mg5Var.d4);
                mg5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
