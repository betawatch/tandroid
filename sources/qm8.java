// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm8 b;

    public /* synthetic */ qm8(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        switch (b) {
            case 0:
                sm8Var.getClass();
                sm8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm8Var.invalidate();
                break;
            default:
                sm8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm8Var.invalidate();
                break;
        }
    }
}
