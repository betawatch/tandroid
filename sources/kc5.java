// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kc5 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ kc5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.P3.h(null);
                pl.X3(nd5Var.a4);
                nd5Var.b.requestLayout();
                break;
            default:
                nd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.P3.h(null);
                pl.X3(nd5Var.a4);
                nd5Var.b.requestLayout();
                break;
        }
        return false;
    }
}
