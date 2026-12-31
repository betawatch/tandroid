// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k61 b;

    public /* synthetic */ i61(k61 k61Var, byte b) {
        this.a = b;
        this.b = k61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k61 k61Var = this.b;
        switch (b) {
            case 0:
                k61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                k61Var.invalidate();
                break;
            case 1:
                k61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                break;
            case 2:
                k61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                break;
            case 3:
                k61Var.getClass();
                k61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                break;
            default:
                k61Var.getClass();
                k61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k61Var.invalidate();
                break;
        }
    }
}
