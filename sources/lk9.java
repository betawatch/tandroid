// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lk9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ wk9 b;

    public lk9(wk9 wk9Var, float f) {
        this.b = wk9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        wk9 wk9Var = this.b;
        wk9Var.s0 = floatValue;
        wk9Var.r0 = (1.0f - floatValue) * this.a;
        wk9Var.invalidate();
    }
}
