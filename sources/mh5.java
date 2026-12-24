// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mh5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh5 b;

    public /* synthetic */ mh5(qh5 qh5Var, byte b) {
        this.a = b;
        this.b = qh5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qh5 qh5Var = this.b;
        switch (b) {
            case 0:
                qh5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qh5Var.i();
                oh5 oh5Var = qh5Var.a;
                if (oh5Var.getParent() != null) {
                    qh5Var.n.updateViewLayout(oh5Var, qh5Var.s);
                    break;
                }
                break;
            default:
                qh5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oh5 oh5Var2 = qh5Var.a;
                if (oh5Var2.getParent() != null) {
                    qh5Var.n.updateViewLayout(oh5Var2, qh5Var.s);
                    break;
                }
                break;
        }
    }
}
