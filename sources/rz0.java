// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;

    public /* synthetic */ rz0(d01 d01Var, byte b) {
        this.a = b;
        this.b = d01Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz0 uz0Var = d01Var.c;
                if (uz0Var != null) {
                    uz0Var.invalidate();
                    break;
                }
                break;
            case 1:
                d01Var.b0();
                break;
            case 2:
                d01Var.E0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz0 uz0Var2 = d01Var.c;
                if (uz0Var2 != null) {
                    uz0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                d01Var.b0();
                break;
            case 4:
                d01Var.b0();
                break;
            case 5:
                d01Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                d01Var.t0(d01Var.a0.intValue(), intValue, intValue);
                break;
        }
    }
}
