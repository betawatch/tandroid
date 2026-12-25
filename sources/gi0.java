// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gi0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji0 b;

    public /* synthetic */ gi0(ji0 ji0Var, byte b) {
        this.a = b;
        this.b = ji0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ji0 ji0Var = this.b;
        switch (b) {
            case 0:
                ji0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.L = true;
                ji0Var.invalidate();
                break;
            case 1:
                ji0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.L = true;
                ji0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0Var.z0 = floatValue;
                ji0Var.x0.setAlpha(floatValue);
                ji0Var.invalidate();
                break;
        }
    }
}
