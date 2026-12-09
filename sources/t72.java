// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x72 b;

    public /* synthetic */ t72(x72 x72Var, byte b) {
        this.a = b;
        this.b = x72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x72 x72Var = this.b;
        switch (b) {
            case 0:
                x72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x72Var.invalidate();
                break;
            default:
                x72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x72Var.invalidate();
                break;
        }
    }
}
