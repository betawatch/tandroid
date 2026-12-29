// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ce9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ ne9 b;

    public ce9(ne9 ne9Var, float f) {
        this.b = ne9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ne9 ne9Var = this.b;
        ne9Var.s0 = floatValue;
        ne9Var.r0 = (1.0f - floatValue) * this.a;
        ne9Var.invalidate();
    }
}
