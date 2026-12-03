// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g99 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ r99 b;

    public g99(r99 r99Var, float f) {
        this.b = r99Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        r99 r99Var = this.b;
        r99Var.p0 = floatValue;
        r99Var.o0 = (1.0f - floatValue) * this.a;
        r99Var.invalidate();
    }
}
