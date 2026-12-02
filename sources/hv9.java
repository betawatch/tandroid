// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ hv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                yv9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                yv9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv9Var.f.requestLayout();
                break;
            default:
                yv9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lqa lqaVar = yv9Var.F;
                if (lqaVar.getTitleTextView() != null) {
                    lqaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
