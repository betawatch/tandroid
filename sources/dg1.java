// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eg1 b;

    public /* synthetic */ dg1(eg1 eg1Var, byte b) {
        this.a = b;
        this.b = eg1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        eg1 eg1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg1Var.n = floatValue;
                eg1Var.f.setTranslationX(floatValue * bm.M(16.0f));
                eg1Var.d.setAlpha(eg1Var.n);
                break;
            default:
                eg1Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int i = cyb.t6;
                yxb yxbVar = eg1Var.b;
                int f = hp2.f(eg1Var.F, cyb.u0(i, yxbVar), cyb.u0(cyb.h6, yxbVar));
                eg1Var.e.b(f);
                eg1Var.f.setTextColor(f);
                break;
        }
    }
}
