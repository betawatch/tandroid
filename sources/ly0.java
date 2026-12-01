// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;

    public /* synthetic */ ly0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                break;
            case 1:
                sy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                sy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy0Var.invalidate();
                break;
        }
    }
}
