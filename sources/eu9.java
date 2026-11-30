// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu9 b;

    public /* synthetic */ eu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                vu9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                vu9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vu9Var.f.requestLayout();
                break;
            default:
                vu9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cpa cpaVar = vu9Var.F;
                if (cpaVar.getTitleTextView() != null) {
                    cpaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
