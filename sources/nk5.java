// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nk5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl5 b;

    public /* synthetic */ nk5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                pl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.S3.h(null);
                an.a4(pl5Var.d4);
                pl5Var.b.requestLayout();
                break;
            default:
                pl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.S3.h(null);
                an.a4(pl5Var.d4);
                pl5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
