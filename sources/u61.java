// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w61 b;

    public /* synthetic */ u61(w61 w61Var, byte b) {
        this.a = b;
        this.b = w61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w61 w61Var = this.b;
        switch (b) {
            case 0:
                w61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                w61Var.invalidate();
                break;
            case 1:
                w61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                break;
            case 2:
                w61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                break;
            case 3:
                w61Var.getClass();
                w61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                break;
            default:
                w61Var.getClass();
                w61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w61Var.invalidate();
                break;
        }
    }
}
