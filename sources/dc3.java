// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc3 b;

    public /* synthetic */ dc3(lc3 lc3Var, ub9 ub9Var, byte b) {
        this.a = b;
        this.b = lc3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lc3 lc3Var = this.b;
        switch (b) {
            case 0:
                lc3Var.Q();
                break;
            default:
                lc3Var.M();
                break;
        }
    }
}
