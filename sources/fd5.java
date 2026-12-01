// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld5 b;

    public /* synthetic */ fd5(ld5 ld5Var, byte b) {
        this.a = b;
        this.b = ld5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld5Var.a0 = floatValue;
                ld5Var.b0.setAlpha(floatValue);
                ld5Var.a.invalidate();
                break;
            default:
                hd5 hd5Var = ld5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !ld5Var.I0) {
                    ld5Var.x0.setAlpha(1.0f);
                    ld5Var.I0 = true;
                    hd5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                ld5Var.x0.setRotationY(f);
                hd5Var.d.setRotationY(f);
                break;
        }
    }
}
