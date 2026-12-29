// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg1 b;

    public /* synthetic */ ig1(jg1 jg1Var, byte b) {
        this.a = b;
        this.b = jg1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jg1 jg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg1Var.n = floatValue;
                jg1Var.f.setTranslationX(floatValue * nm.M(16.0f));
                jg1Var.d.setAlpha(jg1Var.n);
                break;
            default:
                jg1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = yle.t6;
                ule uleVar = jg1Var.b;
                int f = so2.f(jg1Var.J, yle.u0(i, uleVar), yle.u0(yle.h6, uleVar));
                jg1Var.e.b(f);
                jg1Var.f.setTextColor(f);
                break;
        }
    }
}
