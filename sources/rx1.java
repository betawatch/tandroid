// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv7 b;

    public /* synthetic */ rx1(dv7 dv7Var, byte b) {
        this.a = b;
        this.b = dv7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                dv7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
