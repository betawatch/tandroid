// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class do9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so9 b;

    public /* synthetic */ do9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                so9Var.A0();
                so9Var.Q.setTranslationX(bm.X1(so9Var.J, so9Var.H[0] - so9Var.I[0], 0));
                so9Var.Q.setTranslationY(bm.X1(so9Var.J, so9Var.H[1] - so9Var.I[1], 0));
                so9Var.P.invalidate();
                break;
            default:
                so9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                so9Var.c0();
                break;
        }
    }
}
