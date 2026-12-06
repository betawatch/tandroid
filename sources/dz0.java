// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz0 b;

    public /* synthetic */ dz0(kz0 kz0Var, byte b) {
        this.a = b;
        this.b = kz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kz0 kz0Var = this.b;
        switch (b) {
            case 0:
                kz0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz0Var.invalidate();
                break;
            case 1:
                kz0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                kz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz0Var.invalidate();
                break;
        }
    }
}
