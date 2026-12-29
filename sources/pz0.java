// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz0 b;

    public /* synthetic */ pz0(xz0 xz0Var, byte b) {
        this.a = b;
        this.b = xz0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xz0 xz0Var = this.b;
        switch (b) {
            case 0:
                xz0Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz0Var.invalidate();
                break;
            case 1:
                xz0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                xz0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz0Var.invalidate();
                break;
        }
    }
}
