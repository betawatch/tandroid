// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ lo1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.md();
                break;
            case 1:
                qx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.W7();
                break;
            case 2:
                qx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.W7();
                break;
            case 3:
                qx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qx1Var.md();
                break;
            default:
                qx1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw1 dw1Var = qx1Var.q1;
                if (dw1Var != null) {
                    dw1Var.invalidate();
                    qx1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
