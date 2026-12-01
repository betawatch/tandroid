// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h98 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ h98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                xa8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xa8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xa8Var.j3 = floatValue;
                xa8Var.h3.setTransitionProgress(floatValue);
                break;
            default:
                xa8Var.D0(valueAnimator);
                break;
        }
    }
}
