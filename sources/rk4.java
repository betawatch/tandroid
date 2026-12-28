// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk4 b;

    public /* synthetic */ rk4(yk4 yk4Var, byte b) {
        this.a = b;
        this.b = yk4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk4 yk4Var = this.b;
        switch (b) {
            case 0:
                yk4Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk4Var.invalidate();
                break;
            default:
                yk4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk4Var.invalidate();
                break;
        }
    }
}
