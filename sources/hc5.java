// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc5 b;

    public /* synthetic */ hc5(kc5 kc5Var, byte b) {
        this.a = b;
        this.b = kc5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kc5 kc5Var = this.b;
        switch (b) {
            case 0:
                kc5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5Var.invalidate();
                break;
            default:
                kc5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5Var.c = floatValue;
                ha5 ha5Var = kc5Var.k0;
                ha5Var.u3.setAlpha(1.0f - floatValue);
                b95 b95Var = ha5Var.H1;
                b95Var.setAlpha((1.0f - ha5Var.T3.c) * (b95Var.getTag() != null ? 1.0f : 0.0f));
                ha5Var.z1(ha5Var.s2);
                kc5Var.j();
                break;
        }
    }
}
