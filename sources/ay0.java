// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy0 b;

    public /* synthetic */ ay0(hy0 hy0Var, byte b) {
        this.a = b;
        this.b = hy0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hy0 hy0Var = this.b;
        switch (b) {
            case 0:
                hy0Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                break;
            case 1:
                hy0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                hy0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hy0Var.invalidate();
                break;
        }
    }
}
