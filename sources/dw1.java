// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn7 b;

    public /* synthetic */ dw1(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                kn7Var.t(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
