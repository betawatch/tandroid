// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm5 b;

    public /* synthetic */ km5(pm5 pm5Var, byte b) {
        this.a = b;
        this.b = pm5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm5Var.d0 = floatValue;
                pm5Var.e0.setAlpha(floatValue);
                pm5Var.a.invalidate();
                break;
            default:
                lm5 lm5Var = pm5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !pm5Var.L0) {
                    pm5Var.A0.setAlpha(1.0f);
                    pm5Var.L0 = true;
                    lm5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                pm5Var.A0.setRotationY(f);
                lm5Var.d.setRotationY(f);
                break;
        }
    }
}
