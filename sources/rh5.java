// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh5 b;

    public /* synthetic */ rh5(uh5 uh5Var, byte b) {
        this.a = b;
        this.b = uh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uh5 uh5Var = this.b;
        switch (b) {
            case 0:
                uh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.invalidate();
                break;
            default:
                uh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uh5Var.c = floatValue;
                sf5 sf5Var = uh5Var.k0;
                sf5Var.q3.setAlpha(1.0f - floatValue);
                me5 me5Var = sf5Var.D1;
                me5Var.setAlpha((1.0f - sf5Var.P3.c) * (me5Var.getTag() != null ? 1.0f : 0.0f));
                sf5Var.t1(sf5Var.o2);
                uh5Var.j();
                break;
        }
    }
}
