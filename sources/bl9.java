// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bl9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql9 b;

    public /* synthetic */ bl9(ql9 ql9Var, byte b) {
        this.a = b;
        this.b = ql9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                ql9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ql9Var.z0();
                ql9Var.Q.setTranslationX(gl.V1(ql9Var.J, ql9Var.H[0] - ql9Var.I[0], 0));
                ql9Var.Q.setTranslationY(gl.V1(ql9Var.J, ql9Var.H[1] - ql9Var.I[1], 0));
                ql9Var.P.invalidate();
                break;
            default:
                ql9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ql9Var.b0();
                break;
        }
    }
}
