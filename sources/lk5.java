// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lk5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ lk5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                nl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                nl5Var.S3.h(null);
                an.a4(nl5Var.d4);
                nl5Var.b.requestLayout();
                break;
            default:
                nl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                nl5Var.S3.h(null);
                an.a4(nl5Var.d4);
                nl5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
