// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn7 b;

    public /* synthetic */ sv1(wn7 wn7Var, byte b) {
        this.a = b;
        this.b = wn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wn7 wn7Var = this.b;
        switch (b) {
            case 0:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                wn7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
