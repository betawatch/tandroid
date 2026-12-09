// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yh3 b;

    public /* synthetic */ oh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yh3 yh3Var = this.b;
        switch (b) {
            case 0:
                yh3Var.V3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                break;
            case 1:
                yh3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                break;
            default:
                yh3Var.y4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh3Var.invalidate();
                break;
        }
    }
}
