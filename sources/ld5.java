// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od5 b;

    public /* synthetic */ ld5(od5 od5Var, byte b) {
        this.a = b;
        this.b = od5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        od5 od5Var = this.b;
        switch (b) {
            case 0:
                od5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od5Var.invalidate();
                break;
            default:
                od5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od5Var.c = floatValue;
                lb5 lb5Var = od5Var.k0;
                lb5Var.u3.setAlpha(1.0f - floatValue);
                fa5 fa5Var = lb5Var.H1;
                fa5Var.setAlpha((1.0f - lb5Var.T3.c) * (fa5Var.getTag() != null ? 1.0f : 0.0f));
                lb5Var.z1(lb5Var.s2);
                od5Var.j();
                break;
        }
    }
}
