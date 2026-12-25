// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sk5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul5 b;

    public /* synthetic */ sk5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                ul5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.S3.h(null);
                cn.Z3(ul5Var.d4);
                ul5Var.b.requestLayout();
                break;
            default:
                ul5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.S3.h(null);
                cn.Z3(ul5Var.d4);
                ul5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
