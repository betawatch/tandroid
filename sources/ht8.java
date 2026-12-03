// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt8 b;

    public /* synthetic */ ht8(mt8 mt8Var, byte b) {
        this.a = b;
        this.b = mt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                mt8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt8Var.invalidate();
                break;
            case 1:
                mt8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = mt8Var.J + ol.M(28.0f);
                float M2 = mt8Var.K + ol.M(52.0f);
                float f = mt8Var.E;
                mt8Var.H = M - (M * f);
                mt8Var.I = M2 - (f * M2);
                mt8Var.invalidate();
                break;
            case 2:
                mt8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (ol.q.x - ol.M(36.0f)) - ol.M(52.0f);
                kt8 kt8Var = mt8Var.c;
                kt8Var.getLayoutParams().width = ol.M(52.0f) + ((int) (M3 * mt8Var.F));
                kt8Var.requestLayout();
                break;
            default:
                mt8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt8Var.e();
                break;
        }
    }
}
