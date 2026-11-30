// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo4 b;

    public /* synthetic */ mo4(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                oo4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                break;
            case 1:
                oo4Var.getClass();
                oo4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                oo4Var.invalidate();
                break;
            default:
                oo4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                break;
        }
    }
}
