// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g78 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ g78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                x88Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x88Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x88Var.j3 = floatValue;
                x88Var.h3.setTransitionProgress(floatValue);
                break;
            default:
                x88Var.D0(valueAnimator);
                break;
        }
    }
}
