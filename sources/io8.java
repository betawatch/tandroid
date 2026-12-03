// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo8 b;

    public /* synthetic */ io8(lo8 lo8Var, byte b) {
        this.a = b;
        this.b = lo8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lo8 lo8Var = this.b;
        switch (b) {
            case 0:
                lo8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo8Var.c(true);
                break;
            default:
                lo8Var.getClass();
                lo8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lo8Var.c(true);
                break;
        }
    }
}
