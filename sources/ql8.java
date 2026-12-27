// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ql8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ ql8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                fn8Var.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn8Var.X2 = floatValue;
                fn8Var.V2.setTransitionProgress(floatValue);
                break;
            default:
                fn8Var.x0(valueAnimator);
                break;
        }
    }
}
