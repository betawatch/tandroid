// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm8 b;

    public /* synthetic */ om8(rm8 rm8Var, byte b) {
        this.a = b;
        this.b = rm8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rm8 rm8Var = this.b;
        switch (b) {
            case 0:
                rm8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.c(true);
                break;
            default:
                rm8Var.getClass();
                rm8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.c(true);
                break;
        }
    }
}
