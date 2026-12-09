// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw8 b;

    public /* synthetic */ cw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                hw8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw8Var.invalidate();
                break;
            case 1:
                hw8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = hw8Var.J + bm.M(28.0f);
                float M2 = hw8Var.K + bm.M(52.0f);
                float f = hw8Var.E;
                hw8Var.H = M - (M * f);
                hw8Var.I = M2 - (f * M2);
                hw8Var.invalidate();
                break;
            case 2:
                hw8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                fw8 fw8Var = hw8Var.c;
                fw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M3 * hw8Var.F));
                fw8Var.requestLayout();
                break;
            default:
                hw8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hw8Var.e();
                break;
        }
    }
}
