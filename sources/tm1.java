// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;

    public /* synthetic */ tm1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Tc();
                break;
            case 1:
                cw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.N7();
                break;
            case 2:
                cw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.N7();
                break;
            case 3:
                cw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Tc();
                break;
            default:
                cw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qu1 qu1Var = cw1Var.m1;
                if (qu1Var != null) {
                    qu1Var.invalidate();
                    cw1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
