// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw8 b;

    public /* synthetic */ mw8(rw8 rw8Var, byte b) {
        this.a = b;
        this.b = rw8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rw8 rw8Var = this.b;
        switch (b) {
            case 0:
                rw8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rw8Var.invalidate();
                break;
            case 1:
                rw8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = rw8Var.M + nm.M(28.0f);
                float M2 = rw8Var.N + nm.M(52.0f);
                float f = rw8Var.H;
                rw8Var.K = M - (M * f);
                rw8Var.L = M2 - (f * M2);
                rw8Var.invalidate();
                break;
            case 2:
                rw8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (nm.q.x - nm.M(36.0f)) - nm.M(52.0f);
                pw8 pw8Var = rw8Var.c;
                pw8Var.getLayoutParams().width = nm.M(52.0f) + ((int) (M3 * rw8Var.I));
                pw8Var.requestLayout();
                break;
            default:
                rw8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rw8Var.e();
                break;
        }
    }
}
