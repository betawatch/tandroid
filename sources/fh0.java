// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fh0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih0 b;

    public /* synthetic */ fh0(ih0 ih0Var, byte b) {
        this.a = b;
        this.b = ih0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ih0 ih0Var = this.b;
        switch (b) {
            case 0:
                ih0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.L = true;
                ih0Var.invalidate();
                break;
            case 1:
                ih0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.L = true;
                ih0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0Var.z0 = floatValue;
                ih0Var.x0.setAlpha(floatValue);
                ih0Var.invalidate();
                break;
        }
    }
}
