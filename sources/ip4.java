// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp4 b;

    public /* synthetic */ ip4(kp4 kp4Var, byte b) {
        this.a = b;
        this.b = kp4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kp4 kp4Var = this.b;
        switch (b) {
            case 0:
                kp4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                break;
            case 1:
                kp4Var.getClass();
                kp4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kp4Var.invalidate();
                break;
            default:
                kp4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                break;
        }
    }
}
