// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0 b;

    public /* synthetic */ jy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                vy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my0 my0Var = vy0Var.c;
                if (my0Var != null) {
                    my0Var.invalidate();
                    break;
                }
                break;
            case 1:
                vy0Var.b0();
                break;
            case 2:
                vy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                my0 my0Var2 = vy0Var.c;
                if (my0Var2 != null) {
                    my0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                vy0Var.b0();
                break;
            case 4:
                vy0Var.b0();
                break;
            case 5:
                vy0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vy0Var.s0(vy0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
