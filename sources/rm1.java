// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ im1 c;

    public /* synthetic */ rm1(zv1 zv1Var, im1 im1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = im1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        im1 im1Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.ea = bm.M(30.0f) * floatValue;
                zv1Var.L7();
                im1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zv1Var.ea = bm.M(30.0f) * floatValue2;
                zv1Var.L7();
                zv1Var.N7();
                im1Var.setAlpha(floatValue2);
                break;
        }
    }
}
