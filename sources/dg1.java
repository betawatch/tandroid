// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                int i = vxb.t6;
                rxb rxbVar = eg1Var.b;
                int f = hp2.f(eg1Var.F, vxb.u0(i, rxbVar), vxb.u0(vxb.h6, rxbVar));
                eg1Var.e.b(f);
                eg1Var.f.setTextColor(f);
                break;
        }
    }
}
