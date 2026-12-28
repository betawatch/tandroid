// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class io9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo9 b;

    public /* synthetic */ io9(xo9 xo9Var, byte b) {
        this.a = b;
        this.b = xo9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                xo9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo9Var.I0();
                xo9Var.T.setTranslationX(nm.Y1(xo9Var.M, xo9Var.K[0] - xo9Var.L[0], 0));
                xo9Var.T.setTranslationY(nm.Y1(xo9Var.M, xo9Var.K[1] - xo9Var.L[1], 0));
                xo9Var.S.invalidate();
                break;
            default:
                xo9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xo9Var.k0();
                break;
        }
    }
}
