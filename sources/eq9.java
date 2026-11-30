// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq9 b;

    public /* synthetic */ eq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                hq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq9Var.g();
                break;
            default:
                hq9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hq9Var.g();
                break;
        }
    }
}
