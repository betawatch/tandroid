// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ fl1 c;

    public /* synthetic */ ol1(cv1 cv1Var, fl1 fl1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = fl1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fl1 fl1Var = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Y9 = gl.M(30.0f) * floatValue;
                cv1Var.N7();
                fl1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv1Var.Y9 = gl.M(30.0f) * floatValue2;
                cv1Var.N7();
                cv1Var.P7();
                fl1Var.setAlpha(floatValue2);
                break;
        }
    }
}
