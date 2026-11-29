// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c61 b;

    public /* synthetic */ a61(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                c61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                c61Var.invalidate();
                break;
            case 1:
                c61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                break;
            case 2:
                c61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                break;
            case 3:
                c61Var.getClass();
                c61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                break;
            default:
                c61Var.getClass();
                c61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c61Var.invalidate();
                break;
        }
    }
}
