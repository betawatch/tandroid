// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ qm1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Uc();
                break;
            case 1:
                zv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.O7();
                break;
            case 2:
                zv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.O7();
                break;
            case 3:
                zv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Uc();
                break;
            default:
                zv1Var.b9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu1 nu1Var = zv1Var.m1;
                if (nu1Var != null) {
                    nu1Var.invalidate();
                    zv1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
