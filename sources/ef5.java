// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf5 b;

    public /* synthetic */ ef5(hf5 hf5Var, byte b) {
        this.a = b;
        this.b = hf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hf5 hf5Var = this.b;
        switch (b) {
            case 0:
                hf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.invalidate();
                break;
            default:
                hf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.c = floatValue;
                ed5 ed5Var = hf5Var.k0;
                ed5Var.q3.setAlpha(1.0f - floatValue);
                xb5 xb5Var = ed5Var.D1;
                xb5Var.setAlpha((1.0f - ed5Var.P3.c) * (xb5Var.getTag() != null ? 1.0f : 0.0f));
                ed5Var.t1(ed5Var.o2);
                hf5Var.j();
                break;
        }
    }
}
