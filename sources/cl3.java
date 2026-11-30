// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el3 b;

    public /* synthetic */ cl3(el3 el3Var, byte b) {
        this.a = b;
        this.b = el3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        el3 el3Var = this.b;
        switch (b) {
            case 0:
                el3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el3Var.requestLayout();
                yt2 yt2Var = el3Var.c;
                if (yt2Var != null) {
                    yt2Var.accept(Float.valueOf(el3Var.a));
                    break;
                }
                break;
            default:
                el3Var.getClass();
                el3Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                el3Var.requestLayout();
                yt2 yt2Var2 = el3Var.c;
                if (yt2Var2 != null) {
                    yt2Var2.accept(Float.valueOf(el3Var.a));
                    break;
                }
                break;
        }
    }
}
