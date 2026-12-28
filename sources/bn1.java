// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ bn1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.md();
                break;
            case 1:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                break;
            case 2:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                break;
            case 3:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.md();
                break;
            default:
                yv1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu1 pu1Var = yv1Var.q1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                    yv1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
