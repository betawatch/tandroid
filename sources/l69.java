// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ x69 b;

    public l69(x69 x69Var, float f) {
        this.b = x69Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        x69 x69Var = this.b;
        x69Var.p0 = floatValue;
        x69Var.o0 = (1.0f - floatValue) * this.a;
        x69Var.invalidate();
    }
}
