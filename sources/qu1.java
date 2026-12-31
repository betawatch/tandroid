// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vk7 b;

    public /* synthetic */ qu1(vk7 vk7Var, byte b) {
        this.a = b;
        this.b = vk7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vk7 vk7Var = this.b;
        switch (b) {
            case 0:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                vk7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
