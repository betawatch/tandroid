// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es4 b;

    public /* synthetic */ cs4(es4 es4Var, byte b) {
        this.a = b;
        this.b = es4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        es4 es4Var = this.b;
        switch (b) {
            case 0:
                es4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es4Var.invalidate();
                break;
            case 1:
                es4Var.getClass();
                es4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                es4Var.invalidate();
                break;
            default:
                es4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                es4Var.invalidate();
                break;
        }
    }
}
