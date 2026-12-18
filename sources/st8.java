// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut8 b;

    public /* synthetic */ st8(ut8 ut8Var, byte b) {
        this.a = b;
        this.b = ut8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                ut8Var.getClass();
                ut8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut8Var.invalidate();
                break;
            default:
                ut8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut8Var.invalidate();
                break;
        }
    }
}
