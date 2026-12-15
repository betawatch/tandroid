// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ug0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg0 b;

    public /* synthetic */ ug0(xg0 xg0Var, byte b) {
        this.a = b;
        this.b = xg0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xg0 xg0Var = this.b;
        switch (b) {
            case 0:
                xg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.I = true;
                xg0Var.invalidate();
                break;
            case 1:
                xg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.I = true;
                xg0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0Var.w0 = floatValue;
                xg0Var.u0.setAlpha(floatValue);
                xg0Var.invalidate();
                break;
        }
    }
}
