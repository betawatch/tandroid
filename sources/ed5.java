// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd5 b;

    public /* synthetic */ ed5(kd5 kd5Var, byte b) {
        this.a = b;
        this.b = kd5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd5Var.a0 = floatValue;
                kd5Var.b0.setAlpha(floatValue);
                kd5Var.a.invalidate();
                break;
            default:
                gd5 gd5Var = kd5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !kd5Var.I0) {
                    kd5Var.x0.setAlpha(1.0f);
                    kd5Var.I0 = true;
                    gd5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                kd5Var.x0.setRotationY(f);
                gd5Var.d.setRotationY(f);
                break;
        }
    }
}
