// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf5 b;

    public /* synthetic */ mf5(pf5 pf5Var, byte b) {
        this.a = b;
        this.b = pf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pf5 pf5Var = this.b;
        switch (b) {
            case 0:
                pf5Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.invalidate();
                break;
            default:
                pf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf5Var.c = floatValue;
                nd5 nd5Var = pf5Var.k0;
                nd5Var.q3.setAlpha(1.0f - floatValue);
                gc5 gc5Var = nd5Var.D1;
                gc5Var.setAlpha((1.0f - nd5Var.P3.c) * (gc5Var.getTag() != null ? 1.0f : 0.0f));
                nd5Var.t1(nd5Var.o2);
                pf5Var.j();
                break;
        }
    }
}
