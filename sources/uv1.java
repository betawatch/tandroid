// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml7 b;

    public /* synthetic */ uv1(ml7 ml7Var, byte b) {
        this.a = b;
        this.b = ml7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ml7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
