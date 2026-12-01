// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk6 b;

    public /* synthetic */ qh6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk6Var.c.setAlpha(floatValue);
                xk6Var.c.setTranslationY((1.0f - floatValue) * gl.M(230.0f));
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk6Var.c.setAlpha(floatValue2);
                xk6Var.c.setTranslationY((1.0f - floatValue2) * gl.M(230.0f));
                break;
            default:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = (0.9f * floatValue3) + 0.1f;
                xk6Var.W.setScaleX(f);
                xk6Var.W.setScaleY(f);
                xk6Var.W.setAlpha(floatValue3);
                break;
        }
    }
}
