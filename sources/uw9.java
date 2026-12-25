// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx9 b;

    public /* synthetic */ uw9(kx9 kx9Var, byte b) {
        this.a = b;
        this.b = kx9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                kx9Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kx9Var.I0();
                kx9Var.T.setTranslationX(cn.Y1(kx9Var.M, kx9Var.K[0] - kx9Var.L[0], 0));
                kx9Var.T.setTranslationY(cn.Y1(kx9Var.M, kx9Var.K[1] - kx9Var.L[1], 0));
                kx9Var.S.invalidate();
                break;
            default:
                kx9Var.U0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kx9Var.j0();
                break;
        }
    }
}
