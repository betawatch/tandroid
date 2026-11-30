// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lb5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb5 b;

    public /* synthetic */ lb5(pb5 pb5Var, byte b) {
        this.a = b;
        this.b = pb5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pb5 pb5Var = this.b;
        switch (b) {
            case 0:
                pb5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pb5Var.i();
                nb5 nb5Var = pb5Var.a;
                if (nb5Var.getParent() != null) {
                    pb5Var.n.updateViewLayout(nb5Var, pb5Var.s);
                    break;
                }
                break;
            default:
                pb5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb5 nb5Var2 = pb5Var.a;
                if (nb5Var2.getParent() != null) {
                    pb5Var.n.updateViewLayout(nb5Var2, pb5Var.s);
                    break;
                }
                break;
        }
    }
}
