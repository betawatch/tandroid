// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cc5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ cc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                fd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.P3.h(null);
                pl.X3(fd5Var.a4);
                fd5Var.b.requestLayout();
                break;
            default:
                fd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.P3.h(null);
                pl.X3(fd5Var.a4);
                fd5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
