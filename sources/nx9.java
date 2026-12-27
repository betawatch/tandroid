// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey9 b;

    public /* synthetic */ nx9(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                ey9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey9Var.I0();
                ey9Var.T.setTranslationX(an.Y1(ey9Var.M, ey9Var.K[0] - ey9Var.L[0], 0));
                ey9Var.T.setTranslationY(an.Y1(ey9Var.M, ey9Var.K[1] - ey9Var.L[1], 0));
                ey9Var.S.invalidate();
                break;
            default:
                ey9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ey9Var.k0();
                break;
        }
    }
}
