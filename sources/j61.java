// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ j61(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                l61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                l61Var.invalidate();
                break;
            case 1:
                l61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                break;
            case 2:
                l61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                break;
            case 3:
                l61Var.getClass();
                l61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                break;
            default:
                l61Var.getClass();
                l61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.invalidate();
                break;
        }
    }
}
