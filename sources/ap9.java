// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ap9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;

    public /* synthetic */ ap9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                pp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pp9Var.B0();
                pp9Var.Q.setTranslationX(bm.X1(pp9Var.J, pp9Var.H[0] - pp9Var.I[0], 0));
                pp9Var.Q.setTranslationY(bm.X1(pp9Var.J, pp9Var.H[1] - pp9Var.I[1], 0));
                pp9Var.P.invalidate();
                break;
            default:
                pp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pp9Var.d0();
                break;
        }
    }
}
