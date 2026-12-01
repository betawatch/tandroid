// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne5 b;

    public /* synthetic */ ke5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.invalidate();
                break;
            default:
                ne5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne5Var.c = floatValue;
                jc5 jc5Var = ne5Var.k0;
                jc5Var.q3.setAlpha(1.0f - floatValue);
                db5 db5Var = jc5Var.D1;
                db5Var.setAlpha((1.0f - jc5Var.P3.c) * (db5Var.getTag() != null ? 1.0f : 0.0f));
                jc5Var.t1(jc5Var.o2);
                ne5Var.j();
                break;
        }
    }
}
