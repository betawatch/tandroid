// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qe5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue5 b;

    public /* synthetic */ qe5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                ue5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue5Var.i();
                se5 se5Var = ue5Var.a;
                if (se5Var.getParent() != null) {
                    ue5Var.n.updateViewLayout(se5Var, ue5Var.s);
                    break;
                }
                break;
            default:
                ue5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                se5 se5Var2 = ue5Var.a;
                if (se5Var2.getParent() != null) {
                    ue5Var.n.updateViewLayout(se5Var2, ue5Var.s);
                    break;
                }
                break;
        }
    }
}
