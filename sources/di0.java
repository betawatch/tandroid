// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class di0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi0 b;

    public /* synthetic */ di0(gi0 gi0Var, byte b) {
        this.a = b;
        this.b = gi0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gi0 gi0Var = this.b;
        switch (b) {
            case 0:
                gi0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.L = true;
                gi0Var.invalidate();
                break;
            case 1:
                gi0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.L = true;
                gi0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.z0 = floatValue;
                gi0Var.x0.setAlpha(floatValue);
                gi0Var.invalidate();
                break;
        }
    }
}
