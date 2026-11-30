// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u56 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x56 b;
    public final /* synthetic */ w56 c;

    public /* synthetic */ u56(x56 x56Var, w56 w56Var, byte b) {
        this.a = b;
        this.b = x56Var;
        this.c = w56Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w56 w56Var = this.c;
        x56 x56Var = this.b;
        switch (b) {
            case 0:
                w56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x56Var.invalidate();
                break;
            default:
                x56Var.getClass();
                w56Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x56Var.invalidate();
                break;
        }
    }
}
