// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ow9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;

    public /* synthetic */ ow9(fx9 fx9Var, byte b) {
        this.a = b;
        this.b = fx9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                fx9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fx9Var.I0();
                fx9Var.T.setTranslationX(an.Y1(fx9Var.M, fx9Var.K[0] - fx9Var.L[0], 0));
                fx9Var.T.setTranslationY(an.Y1(fx9Var.M, fx9Var.K[1] - fx9Var.L[1], 0));
                fx9Var.S.invalidate();
                break;
            default:
                fx9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fx9Var.k0();
                break;
        }
    }
}
