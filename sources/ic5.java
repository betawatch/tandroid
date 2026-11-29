// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ic5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc5 b;

    public /* synthetic */ ic5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc5Var.i();
                kc5 kc5Var = mc5Var.a;
                if (kc5Var.getParent() != null) {
                    mc5Var.n.updateViewLayout(kc5Var, mc5Var.s);
                    break;
                }
                break;
            default:
                mc5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc5 kc5Var2 = mc5Var.a;
                if (kc5Var2.getParent() != null) {
                    mc5Var.n.updateViewLayout(kc5Var2, mc5Var.s);
                    break;
                }
                break;
        }
    }
}
