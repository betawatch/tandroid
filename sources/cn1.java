// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ cn1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.od();
                break;
            case 1:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                break;
            case 2:
                yv1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.W7();
                break;
            case 3:
                yv1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yv1Var.od();
                break;
            default:
                yv1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qu1 qu1Var = yv1Var.q1;
                if (qu1Var != null) {
                    qu1Var.invalidate();
                    yv1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
