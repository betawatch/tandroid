// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx9 b;

    public /* synthetic */ fx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                wx9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                wx9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wx9Var.f.requestLayout();
                break;
            default:
                wx9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nsa nsaVar = wx9Var.F;
                if (nsaVar.getTitleTextView() != null) {
                    nsaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
