// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg0 b;

    public /* synthetic */ mg0(pg0 pg0Var, byte b) {
        this.a = b;
        this.b = pg0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pg0 pg0Var = this.b;
        switch (b) {
            case 0:
                pg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.I = true;
                pg0Var.invalidate();
                break;
            case 1:
                pg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.I = true;
                pg0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg0Var.w0 = floatValue;
                pg0Var.u0.setAlpha(floatValue);
                pg0Var.invalidate();
                break;
        }
    }
}
