// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi3 b;

    public /* synthetic */ oi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                xi3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                break;
            case 1:
                xi3Var.a4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                break;
            default:
                xi3Var.C4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.invalidate();
                break;
        }
    }
}
