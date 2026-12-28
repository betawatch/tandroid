// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kh0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh0 b;

    public /* synthetic */ kh0(nh0 nh0Var, byte b) {
        this.a = b;
        this.b = nh0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nh0 nh0Var = this.b;
        switch (b) {
            case 0:
                nh0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.L = true;
                nh0Var.invalidate();
                break;
            case 1:
                nh0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.L = true;
                nh0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh0Var.z0 = floatValue;
                nh0Var.x0.setAlpha(floatValue);
                nh0Var.invalidate();
                break;
        }
    }
}
