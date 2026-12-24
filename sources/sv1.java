// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp7 b;

    public /* synthetic */ sv1(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                cp7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
