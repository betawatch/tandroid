// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th5 b;

    public /* synthetic */ qh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                th5Var.i();
                rh5 rh5Var = th5Var.a;
                if (rh5Var.getParent() != null) {
                    th5Var.n.updateViewLayout(rh5Var, th5Var.s);
                    break;
                }
                break;
            default:
                th5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh5 rh5Var2 = th5Var.a;
                if (rh5Var2.getParent() != null) {
                    th5Var.n.updateViewLayout(rh5Var2, th5Var.s);
                    break;
                }
                break;
        }
    }
}
