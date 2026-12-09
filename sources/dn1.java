// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ dn1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Vc();
                break;
            case 1:
                kw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.N7();
                break;
            case 2:
                kw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.N7();
                break;
            case 3:
                kw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kw1Var.Vc();
                break;
            default:
                kw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu1 yu1Var = kw1Var.m1;
                if (yu1Var != null) {
                    yu1Var.invalidate();
                    kw1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
