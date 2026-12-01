// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr9 b;

    public /* synthetic */ hr9(kr9 kr9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr9Var.g();
                break;
            default:
                kr9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr9Var.g();
                break;
        }
    }
}
