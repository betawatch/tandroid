// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh5 b;

    public /* synthetic */ oh5(rh5 rh5Var, byte b) {
        this.a = b;
        this.b = rh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh5 rh5Var = this.b;
        switch (b) {
            case 0:
                rh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh5Var.i();
                ph5 ph5Var = rh5Var.a;
                if (ph5Var.getParent() != null) {
                    rh5Var.n.updateViewLayout(ph5Var, rh5Var.s);
                    break;
                }
                break;
            default:
                rh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ph5 ph5Var2 = rh5Var.a;
                if (ph5Var2.getParent() != null) {
                    rh5Var.n.updateViewLayout(ph5Var2, rh5Var.s);
                    break;
                }
                break;
        }
    }
}
