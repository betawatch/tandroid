// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e59 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k59 b;

    public /* synthetic */ e59(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                k59Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k59Var.invalidate();
                break;
            case 1:
                k59Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = k59Var.M + cn.M(28.0f);
                float M2 = k59Var.N + cn.M(52.0f);
                float f = k59Var.H;
                k59Var.K = M - (M * f);
                k59Var.L = M2 - (f * M2);
                k59Var.invalidate();
                break;
            case 2:
                k59Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (cn.q.x - cn.M(36.0f)) - cn.M(52.0f);
                h59 h59Var = k59Var.c;
                h59Var.getLayoutParams().width = cn.M(52.0f) + ((int) (M3 * k59Var.I));
                h59Var.requestLayout();
                break;
            default:
                k59Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k59Var.e();
                break;
        }
    }
}
