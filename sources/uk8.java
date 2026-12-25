// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class uk8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ uk8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm8Var.X2 = floatValue;
                jm8Var.V2.setTransitionProgress(floatValue);
                break;
            default:
                jm8Var.x0(valueAnimator);
                break;
        }
    }
}
