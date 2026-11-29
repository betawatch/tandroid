// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg3 b;

    public /* synthetic */ ng3(xg3 xg3Var, byte b) {
        this.a = b;
        this.b = xg3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                break;
            case 1:
                xg3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                break;
            default:
                xg3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg3Var.invalidate();
                break;
        }
    }
}
