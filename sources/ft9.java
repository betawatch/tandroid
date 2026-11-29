// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wt9 b;

    public /* synthetic */ ft9(wt9 wt9Var, byte b) {
        this.a = b;
        this.b = wt9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wt9 wt9Var = this.b;
        switch (b) {
            case 0:
                wt9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                wt9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                wt9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wt9Var.f.requestLayout();
                break;
            default:
                wt9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eoa eoaVar = wt9Var.F;
                if (eoaVar.getTitleTextView() != null) {
                    eoaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
