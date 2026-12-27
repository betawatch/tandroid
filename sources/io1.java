// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ zn1 c;

    public /* synthetic */ io1(rx1 rx1Var, zn1 zn1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = zn1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zn1 zn1Var = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.ja = an.M(30.0f) * floatValue;
                rx1Var.W7();
                zn1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.ja = an.M(30.0f) * floatValue2;
                rx1Var.W7();
                rx1Var.Y7();
                zn1Var.setAlpha(floatValue2);
                break;
        }
    }
}
