// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aa5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db5 b;

    public /* synthetic */ aa5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.T3.h(null);
                hm.V3(db5Var.e4);
                db5Var.b.requestLayout();
                break;
            default:
                db5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.T3.h(null);
                hm.V3(db5Var.e4);
                db5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
