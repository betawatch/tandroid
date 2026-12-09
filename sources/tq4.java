// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq4 b;

    public /* synthetic */ tq4(vq4 vq4Var, byte b) {
        this.a = b;
        this.b = vq4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vq4 vq4Var = this.b;
        switch (b) {
            case 0:
                vq4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq4Var.invalidate();
                break;
            case 1:
                vq4Var.getClass();
                vq4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vq4Var.invalidate();
                break;
            default:
                vq4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq4Var.invalidate();
                break;
        }
    }
}
