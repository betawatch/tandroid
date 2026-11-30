// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;

    public /* synthetic */ e62(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
                i62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i62Var.invalidate();
                break;
            default:
                i62Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i62Var.invalidate();
                break;
        }
    }
}
