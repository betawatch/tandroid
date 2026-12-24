// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d81 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f81 b;

    public /* synthetic */ d81(f81 f81Var, byte b) {
        this.a = b;
        this.b = f81Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f81 f81Var = this.b;
        switch (b) {
            case 0:
                f81Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                f81Var.invalidate();
                break;
            case 1:
                f81Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                break;
            case 2:
                f81Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                break;
            case 3:
                f81Var.getClass();
                f81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                break;
            default:
                f81Var.getClass();
                f81Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f81Var.invalidate();
                break;
        }
    }
}
