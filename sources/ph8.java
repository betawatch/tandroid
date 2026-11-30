// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh8 b;

    public /* synthetic */ ph8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.getClass();
                rh8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh8Var.invalidate();
                break;
            default:
                rh8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rh8Var.invalidate();
                break;
        }
    }
}
