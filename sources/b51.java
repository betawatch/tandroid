// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b51 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ b51(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                d51Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d51Var.invalidate();
                break;
            case 1:
                d51Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                break;
            case 2:
                d51Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                break;
            case 3:
                d51Var.getClass();
                d51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                break;
            default:
                d51Var.getClass();
                d51Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d51Var.invalidate();
                break;
        }
    }
}
