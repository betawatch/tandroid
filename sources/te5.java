// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class te5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we5 b;

    public /* synthetic */ te5(we5 we5Var, byte b) {
        this.a = b;
        this.b = we5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        we5 we5Var = this.b;
        switch (b) {
            case 0:
                we5Var.s.x = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                we5Var.i();
                ue5 ue5Var = we5Var.a;
                if (ue5Var.getParent() != null) {
                    we5Var.n.updateViewLayout(ue5Var, we5Var.s);
                    break;
                }
                break;
            default:
                we5Var.s.y = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ue5 ue5Var2 = we5Var.a;
                if (ue5Var2.getParent() != null) {
                    we5Var.n.updateViewLayout(ue5Var2, we5Var.s);
                    break;
                }
                break;
        }
    }
}
