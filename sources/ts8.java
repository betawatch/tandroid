// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys8 b;

    public /* synthetic */ ts8(ys8 ys8Var, byte b) {
        this.a = b;
        this.b = ys8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ys8 ys8Var = this.b;
        switch (b) {
            case 0:
                ys8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ys8Var.invalidate();
                break;
            case 1:
                ys8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = ys8Var.J + gl.M(28.0f);
                float M2 = ys8Var.K + gl.M(52.0f);
                float f = ys8Var.E;
                ys8Var.H = M - (M * f);
                ys8Var.I = M2 - (f * M2);
                ys8Var.invalidate();
                break;
            case 2:
                ys8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                ws8 ws8Var = ys8Var.c;
                ws8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * ys8Var.F));
                ws8Var.requestLayout();
                break;
            default:
                ys8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ys8Var.e();
                break;
        }
    }
}
