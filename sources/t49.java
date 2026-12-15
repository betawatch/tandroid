// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y49 b;

    public /* synthetic */ t49(y49 y49Var, byte b) {
        this.a = b;
        this.b = y49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y49 y49Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y49Var.R = floatValue;
                y49Var.r.setUseGyroscope(floatValue);
                break;
            default:
                y49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y49Var.e();
                break;
        }
    }
}
