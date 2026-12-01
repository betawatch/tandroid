// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv9 b;

    public /* synthetic */ gv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                xv9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                xv9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xv9Var.f.requestLayout();
                break;
            default:
                xv9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kqa kqaVar = xv9Var.F;
                if (kqaVar.getTitleTextView() != null) {
                    kqaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
