// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class od5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd5 b;

    public /* synthetic */ od5(sd5 sd5Var, byte b) {
        this.a = b;
        this.b = sd5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sd5 sd5Var = this.b;
        switch (b) {
            case 0:
                sd5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd5Var.i();
                qd5 qd5Var = sd5Var.a;
                if (qd5Var.getParent() != null) {
                    sd5Var.n.updateViewLayout(qd5Var, sd5Var.s);
                    break;
                }
                break;
            default:
                sd5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd5 qd5Var2 = sd5Var.a;
                if (qd5Var2.getParent() != null) {
                    sd5Var.n.updateViewLayout(qd5Var2, sd5Var.s);
                    break;
                }
                break;
        }
    }
}
