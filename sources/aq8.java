// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq8 b;

    public /* synthetic */ aq8(fq8 fq8Var, byte b) {
        this.a = b;
        this.b = fq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fq8 fq8Var = this.b;
        switch (b) {
            case 0:
                fq8Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq8Var.invalidate();
                break;
            case 1:
                fq8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = fq8Var.M + pm.M(28.0f);
                float M2 = fq8Var.N + pm.M(52.0f);
                float f = fq8Var.H;
                fq8Var.K = M - (M * f);
                fq8Var.L = M2 - (f * M2);
                fq8Var.invalidate();
                break;
            case 2:
                fq8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (pm.q.x - pm.M(36.0f)) - pm.M(52.0f);
                dq8 dq8Var = fq8Var.c;
                dq8Var.getLayoutParams().width = pm.M(52.0f) + ((int) (M3 * fq8Var.I));
                dq8Var.requestLayout();
                break;
            default:
                fq8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fq8Var.e();
                break;
        }
    }
}
