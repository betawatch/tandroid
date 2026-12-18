// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt7 b;

    public /* synthetic */ sw1(rt7 rt7Var, byte b) {
        this.a = b;
        this.b = rt7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                rt7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
