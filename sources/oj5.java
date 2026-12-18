// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oj5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk5 b;

    public /* synthetic */ oj5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                rk5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.S3.h(null);
                cm.Y3(rk5Var.d4);
                rk5Var.b.requestLayout();
                break;
            default:
                rk5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.S3.h(null);
                cm.Y3(rk5Var.d4);
                rk5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
