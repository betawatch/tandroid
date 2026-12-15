// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg5 b;

    public /* synthetic */ sg5(yg5 yg5Var, byte b) {
        this.a = b;
        this.b = yg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        yg5 yg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg5Var.a0 = floatValue;
                yg5Var.b0.setAlpha(floatValue);
                yg5Var.a.invalidate();
                break;
            default:
                ug5 ug5Var = yg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !yg5Var.I0) {
                    yg5Var.x0.setAlpha(1.0f);
                    yg5Var.I0 = true;
                    ug5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                yg5Var.x0.setRotationY(f);
                ug5Var.d.setRotationY(f);
                break;
        }
    }
}
