// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class he5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le5 b;

    public /* synthetic */ he5(le5 le5Var, byte b) {
        this.a = b;
        this.b = le5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        le5 le5Var = this.b;
        switch (b) {
            case 0:
                le5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le5Var.i();
                je5 je5Var = le5Var.a;
                if (je5Var.getParent() != null) {
                    le5Var.n.updateViewLayout(je5Var, le5Var.s);
                    break;
                }
                break;
            default:
                le5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                je5 je5Var2 = le5Var.a;
                if (je5Var2.getParent() != null) {
                    le5Var.n.updateViewLayout(je5Var2, le5Var.s);
                    break;
                }
                break;
        }
    }
}
