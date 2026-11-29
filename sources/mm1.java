// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ dm1 c;

    public /* synthetic */ mm1(zv1 zv1Var, dm1 dm1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = dm1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dm1 dm1Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Y9 = hm.L(30.0f) * floatValue;
                zv1Var.O7();
                dm1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.Y9 = hm.L(30.0f) * floatValue2;
                zv1Var.O7();
                zv1Var.Q7();
                dm1Var.setAlpha(floatValue2);
                break;
        }
    }
}
