// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r39 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w39 b;

    public /* synthetic */ r39(w39 w39Var, byte b) {
        this.a = b;
        this.b = w39Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        w39 w39Var = this.b;
        switch (b) {
            case 0:
                w39Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w39Var.invalidate();
                break;
            case 1:
                w39Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = w39Var.M + cm.M(28.0f);
                float M2 = w39Var.N + cm.M(52.0f);
                float f = w39Var.H;
                w39Var.K = M - (M * f);
                w39Var.L = M2 - (f * M2);
                w39Var.invalidate();
                break;
            case 2:
                w39Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (cm.q.x - cm.M(36.0f)) - cm.M(52.0f);
                u39 u39Var = w39Var.c;
                u39Var.getLayoutParams().width = cm.M(52.0f) + ((int) (M3 * w39Var.I));
                u39Var.requestLayout();
                break;
            default:
                w39Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w39Var.e();
                break;
        }
    }
}
