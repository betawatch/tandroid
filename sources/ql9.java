// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ql9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ bm9 b;

    public ql9(bm9 bm9Var, float f) {
        this.b = bm9Var;
        this.a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        bm9 bm9Var = this.b;
        bm9Var.s0 = floatValue;
        bm9Var.r0 = (1.0f - floatValue) * this.a;
        bm9Var.invalidate();
    }
}
