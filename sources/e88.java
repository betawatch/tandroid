// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e88 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    public /* synthetic */ e88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                t98Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t98Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t98Var.j3 = floatValue;
                t98Var.h3.setTransitionProgress(floatValue);
                break;
            default:
                t98Var.D0(valueAnimator);
                break;
        }
    }
}
