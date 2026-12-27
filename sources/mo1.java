// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ mo1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.md();
                break;
            case 1:
                rx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.W7();
                break;
            case 2:
                rx1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.W7();
                break;
            case 3:
                rx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rx1Var.md();
                break;
            default:
                rx1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew1 ew1Var = rx1Var.q1;
                if (ew1Var != null) {
                    ew1Var.invalidate();
                    rx1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
