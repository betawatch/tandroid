// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n89 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ y89 b;

    public n89(y89 y89Var, float f) {
        this.b = y89Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        y89 y89Var = this.b;
        y89Var.p0 = floatValue;
        y89Var.o0 = (1.0f - floatValue) * this.a;
        y89Var.invalidate();
    }
}
