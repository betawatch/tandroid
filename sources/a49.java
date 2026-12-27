// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g49 b;

    public /* synthetic */ a49(g49 g49Var, byte b) {
        this.a = b;
        this.b = g49Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g49 g49Var = this.b;
        switch (b) {
            case 0:
                g49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g49Var.invalidate();
                break;
            case 1:
                g49Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = g49Var.M + an.M(28.0f);
                float M2 = g49Var.N + an.M(52.0f);
                float f = g49Var.H;
                g49Var.K = M - (M * f);
                g49Var.L = M2 - (f * M2);
                g49Var.invalidate();
                break;
            case 2:
                g49Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (an.q.x - an.M(36.0f)) - an.M(52.0f);
                d49 d49Var = g49Var.c;
                d49Var.getLayoutParams().width = an.M(52.0f) + ((int) (M3 * g49Var.I));
                d49Var.requestLayout();
                break;
            default:
                g49Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g49Var.e();
                break;
        }
    }
}
