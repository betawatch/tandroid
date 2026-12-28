// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n72 b;

    public /* synthetic */ j72(n72 n72Var, byte b) {
        this.a = b;
        this.b = n72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        n72 n72Var = this.b;
        switch (b) {
            case 0:
                n72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.invalidate();
                break;
            default:
                n72Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.invalidate();
                break;
        }
    }
}
