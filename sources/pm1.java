// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ fm1 c;

    public /* synthetic */ pm1(cw1 cw1Var, fm1 fm1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = fm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fm1 fm1Var = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Z9 = pl.M(30.0f) * floatValue;
                cw1Var.N7();
                fm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw1Var.Z9 = pl.M(30.0f) * floatValue2;
                cw1Var.N7();
                cw1Var.P7();
                fm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
