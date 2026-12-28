// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v61 b;

    public /* synthetic */ t61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                v61Var.invalidate();
                break;
            case 1:
                v61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                break;
            case 2:
                v61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                break;
            case 3:
                v61Var.getClass();
                v61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                break;
            default:
                v61Var.getClass();
                v61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.invalidate();
                break;
        }
    }
}
