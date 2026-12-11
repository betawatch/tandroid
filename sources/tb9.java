// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tb9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ ec9 b;

    public tb9(ec9 ec9Var, float f) {
        this.b = ec9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ec9 ec9Var = this.b;
        ec9Var.p0 = floatValue;
        ec9Var.o0 = (1.0f - floatValue) * this.a;
        ec9Var.invalidate();
    }
}
