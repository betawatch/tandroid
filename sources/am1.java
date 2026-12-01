// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class am1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ rl1 c;

    public /* synthetic */ am1(ov1 ov1Var, rl1 rl1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = rl1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rl1 rl1Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Z9 = gl.M(30.0f) * floatValue;
                ov1Var.M7();
                rl1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ov1Var.Z9 = gl.M(30.0f) * floatValue2;
                ov1Var.M7();
                ov1Var.O7();
                rl1Var.setAlpha(floatValue2);
                break;
        }
    }
}
