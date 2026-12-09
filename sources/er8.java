// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hr8 b;

    public /* synthetic */ er8(hr8 hr8Var, byte b) {
        this.a = b;
        this.b = hr8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hr8 hr8Var = this.b;
        switch (b) {
            case 0:
                hr8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr8Var.c(true);
                break;
            default:
                hr8Var.getClass();
                hr8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hr8Var.c(true);
                break;
        }
    }
}
