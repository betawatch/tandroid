// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cz8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz8 b;

    public /* synthetic */ cz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz8Var.R = floatValue;
                hz8Var.r.setUseGyroscope(floatValue);
                break;
            default:
                hz8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hz8Var.e();
                break;
        }
    }
}
