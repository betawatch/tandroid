// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn8 b;

    public /* synthetic */ un8(xn8 xn8Var, byte b) {
        this.a = b;
        this.b = xn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xn8 xn8Var = this.b;
        switch (b) {
            case 0:
                xn8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn8Var.c(true);
                break;
            default:
                xn8Var.getClass();
                xn8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn8Var.c(true);
                break;
        }
    }
}
