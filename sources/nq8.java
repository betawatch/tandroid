// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq8 b;

    public /* synthetic */ nq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                sq8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.invalidate();
                break;
            case 1:
                sq8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float L = sq8Var.J + hm.L(28.0f);
                float L2 = sq8Var.K + hm.L(52.0f);
                float f = sq8Var.E;
                sq8Var.H = L - (L * f);
                sq8Var.I = L2 - (f * L2);
                sq8Var.invalidate();
                break;
            case 2:
                sq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int L3 = (hm.q.x - hm.L(36.0f)) - hm.L(52.0f);
                qq8 qq8Var = sq8Var.c;
                qq8Var.getLayoutParams().width = hm.L(52.0f) + ((int) (L3 * sq8Var.F));
                qq8Var.requestLayout();
                break;
            default:
                sq8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.e();
                break;
        }
    }
}
