// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh1 b;

    public /* synthetic */ ph1(qh1 qh1Var, byte b) {
        this.a = b;
        this.b = qh1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qh1 qh1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qh1Var.n = floatValue;
                qh1Var.f.setTranslationX(floatValue * an.M(16.0f));
                qh1Var.d.setAlpha(qh1Var.n);
                break;
            default:
                qh1Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = ord.t6;
                krd krdVar = qh1Var.b;
                int f = gr2.f(qh1Var.J, ord.u0(i, krdVar), ord.u0(ord.h6, krdVar));
                qh1Var.e.b(f);
                qh1Var.f.setTextColor(f);
                break;
        }
    }
}
