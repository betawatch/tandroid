// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qk9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ bl9 b;

    public qk9(bl9 bl9Var, float f) {
        this.b = bl9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bl9 bl9Var = this.b;
        bl9Var.s0 = floatValue;
        bl9Var.r0 = (1.0f - floatValue) * this.a;
        bl9Var.invalidate();
    }
}
