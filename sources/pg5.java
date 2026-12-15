// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg5 b;

    public /* synthetic */ pg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg5Var.a0 = floatValue;
                vg5Var.b0.setAlpha(floatValue);
                vg5Var.a.invalidate();
                break;
            default:
                rg5 rg5Var = vg5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !vg5Var.I0) {
                    vg5Var.x0.setAlpha(1.0f);
                    vg5Var.I0 = true;
                    rg5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                vg5Var.x0.setRotationY(f);
                rg5Var.d.setRotationY(f);
                break;
        }
    }
}
