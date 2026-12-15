// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh5 b;

    public /* synthetic */ th5(wh5 wh5Var, byte b) {
        this.a = b;
        this.b = wh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wh5 wh5Var = this.b;
        switch (b) {
            case 0:
                wh5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.invalidate();
                break;
            default:
                wh5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh5Var.c = floatValue;
                uf5 uf5Var = wh5Var.k0;
                uf5Var.q3.setAlpha(1.0f - floatValue);
                oe5 oe5Var = uf5Var.D1;
                oe5Var.setAlpha((1.0f - uf5Var.P3.c) * (oe5Var.getTag() != null ? 1.0f : 0.0f));
                uf5Var.t1(uf5Var.o2);
                wh5Var.j();
                break;
        }
    }
}
