// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag3 b;

    public /* synthetic */ qf3(ag3 ag3Var, byte b) {
        this.a = b;
        this.b = ag3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ag3 ag3Var = this.b;
        switch (b) {
            case 0:
                ag3Var.W3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                break;
            case 1:
                ag3Var.X3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                break;
            default:
                ag3Var.z4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag3Var.invalidate();
                break;
        }
    }
}
