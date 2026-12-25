// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b81 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;

    public /* synthetic */ b81(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                d81Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d81Var.invalidate();
                break;
            case 1:
                d81Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                break;
            case 2:
                d81Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                break;
            case 3:
                d81Var.getClass();
                d81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                break;
            default:
                d81Var.getClass();
                d81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d81Var.invalidate();
                break;
        }
    }
}
