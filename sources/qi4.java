// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi4 b;

    public /* synthetic */ qi4(xi4 xi4Var, byte b) {
        this.a = b;
        this.b = xi4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xi4 xi4Var = this.b;
        switch (b) {
            case 0:
                xi4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi4Var.invalidate();
                break;
            default:
                xi4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi4Var.invalidate();
                break;
        }
    }
}
