// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;

    public /* synthetic */ rl9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm9Var.A0();
                gm9Var.Q.setTranslationX(ol.V1(gm9Var.J, gm9Var.H[0] - gm9Var.I[0], 0));
                gm9Var.Q.setTranslationY(ol.V1(gm9Var.J, gm9Var.H[1] - gm9Var.I[1], 0));
                gm9Var.P.invalidate();
                break;
            default:
                gm9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gm9Var.c0();
                break;
        }
    }
}
