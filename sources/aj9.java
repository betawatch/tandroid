// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aj9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj9 b;

    public /* synthetic */ aj9(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj9Var.A0();
                qj9Var.Q.setTranslationX(hm.U1(qj9Var.J, qj9Var.H[0] - qj9Var.I[0], 0));
                qj9Var.Q.setTranslationY(hm.U1(qj9Var.J, qj9Var.H[1] - qj9Var.I[1], 0));
                qj9Var.P.invalidate();
                break;
            default:
                qj9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj9Var.c0();
                break;
        }
    }
}
