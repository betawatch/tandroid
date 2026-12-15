// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp9 b;

    public /* synthetic */ dp9(tp9 tp9Var, byte b) {
        this.a = b;
        this.b = tp9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                tp9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp9Var.B0();
                tp9Var.Q.setTranslationX(bm.X1(tp9Var.J, tp9Var.H[0] - tp9Var.I[0], 0));
                tp9Var.Q.setTranslationY(bm.X1(tp9Var.J, tp9Var.H[1] - tp9Var.I[1], 0));
                tp9Var.P.invalidate();
                break;
            default:
                tp9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp9Var.d0();
                break;
        }
    }
}
