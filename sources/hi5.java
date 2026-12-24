// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ki5 b;

    public /* synthetic */ hi5(ki5 ki5Var, byte b) {
        this.a = b;
        this.b = ki5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ki5 ki5Var = this.b;
        switch (b) {
            case 0:
                ki5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.invalidate();
                break;
            default:
                ki5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki5Var.c = floatValue;
                jg5 jg5Var = ki5Var.k0;
                jg5Var.q3.setAlpha(1.0f - floatValue);
                bf5 bf5Var = jg5Var.D1;
                bf5Var.setAlpha((1.0f - jg5Var.P3.c) * (bf5Var.getTag() != null ? 1.0f : 0.0f));
                jg5Var.u1(jg5Var.o2);
                ki5Var.j();
                break;
        }
    }
}
