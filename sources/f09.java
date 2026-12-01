// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k09 b;

    public /* synthetic */ f09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k09Var.R = floatValue;
                k09Var.r.setUseGyroscope(floatValue);
                break;
            default:
                k09Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k09Var.e();
                break;
        }
    }
}
