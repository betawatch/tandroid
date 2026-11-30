// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;

    public /* synthetic */ sl1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Sc();
                break;
            case 1:
                cv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.N7();
                break;
            case 2:
                cv1Var.cb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.N7();
                break;
            case 3:
                cv1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Sc();
                break;
            default:
                cv1Var.b9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qt1 qt1Var = cv1Var.m1;
                if (qt1Var != null) {
                    qt1Var.invalidate();
                    cv1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
