// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;

    public /* synthetic */ dy9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                uy9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                uy9Var.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy9Var.f.requestLayout();
                break;
            default:
                uy9Var.x0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qta qtaVar = uy9Var.F;
                if (qtaVar.getTitleTextView() != null) {
                    qtaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
        }
    }
}
