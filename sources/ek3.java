// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ ek3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3Var.b5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                zm3Var.h5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                zm3Var.f5(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
