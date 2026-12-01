// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ss8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xs8 b;

    public /* synthetic */ ss8(xs8 xs8Var, byte b) {
        this.a = b;
        this.b = xs8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xs8 xs8Var = this.b;
        switch (b) {
            case 0:
                xs8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xs8Var.invalidate();
                break;
            case 1:
                xs8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = xs8Var.J + gl.M(28.0f);
                float M2 = xs8Var.K + gl.M(52.0f);
                float f = xs8Var.E;
                xs8Var.H = M - (M * f);
                xs8Var.I = M2 - (f * M2);
                xs8Var.invalidate();
                break;
            case 2:
                xs8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                vs8 vs8Var = xs8Var.c;
                vs8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * xs8Var.F));
                vs8Var.requestLayout();
                break;
            default:
                xs8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xs8Var.e();
                break;
        }
    }
}
