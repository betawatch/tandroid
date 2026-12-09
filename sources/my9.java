// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz9 b;

    public /* synthetic */ my9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                dz9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                dz9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz9Var.f.requestLayout();
                break;
            default:
                dz9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xta xtaVar = dz9Var.F;
                if (xtaVar.getTitleTextView() != null) {
                    xtaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
