// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i96 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l96 b;
    public final /* synthetic */ k96 c;

    public /* synthetic */ i96(l96 l96Var, k96 k96Var, byte b) {
        this.a = b;
        this.b = l96Var;
        this.c = k96Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k96 k96Var = this.c;
        l96 l96Var = this.b;
        switch (b) {
            case 0:
                k96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l96Var.invalidate();
                break;
            default:
                l96Var.getClass();
                k96Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l96Var.invalidate();
                break;
        }
    }
}
