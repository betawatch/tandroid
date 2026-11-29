// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;

    public /* synthetic */ sv1(lj7 lj7Var, byte b) {
        this.a = b;
        this.b = lj7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                lj7Var.q(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
