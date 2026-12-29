// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qf5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og5 b;

    public /* synthetic */ qf5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.S3.h(null);
                nm.a4(og5Var.d4);
                og5Var.b.requestLayout();
                break;
            default:
                og5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.S3.h(null);
                nm.a4(og5Var.d4);
                og5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
