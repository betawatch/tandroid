// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ ey0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                qy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0 hy0Var = qy0Var.c;
                if (hy0Var != null) {
                    hy0Var.invalidate();
                    break;
                }
                break;
            case 1:
                qy0Var.b0();
                break;
            case 2:
                qy0Var.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0 hy0Var2 = qy0Var.c;
                if (hy0Var2 != null) {
                    hy0Var2.invalidate();
                    break;
                }
                break;
            case 3:
                qy0Var.b0();
                break;
            case 4:
                qy0Var.b0();
                break;
            case 5:
                qy0Var.b0();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qy0Var.s0(qy0Var.X.intValue(), intValue, intValue);
                break;
        }
    }
}
