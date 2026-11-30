// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr8 b;

    public /* synthetic */ or8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.invalidate();
                break;
            case 1:
                tr8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = tr8Var.J + hl.M(28.0f);
                float M2 = tr8Var.K + hl.M(52.0f);
                float f = tr8Var.E;
                tr8Var.H = M - (M * f);
                tr8Var.I = M2 - (f * M2);
                tr8Var.invalidate();
                break;
            case 2:
                tr8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (hl.q.x - hl.M(36.0f)) - hl.M(52.0f);
                rr8 rr8Var = tr8Var.c;
                rr8Var.getLayoutParams().width = hl.M(52.0f) + ((int) (M3 * tr8Var.F));
                rr8Var.requestLayout();
                break;
            default:
                tr8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tr8Var.e();
                break;
        }
    }
}
