// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class je5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne5 b;

    public /* synthetic */ je5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.i();
                le5 le5Var = ne5Var.a;
                if (le5Var.getParent() != null) {
                    ne5Var.n.updateViewLayout(le5Var, ne5Var.s);
                    break;
                }
                break;
            default:
                ne5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le5 le5Var2 = ne5Var.a;
                if (le5Var2.getParent() != null) {
                    ne5Var.n.updateViewLayout(le5Var2, ne5Var.s);
                    break;
                }
                break;
        }
    }
}
