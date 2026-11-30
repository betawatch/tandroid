// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq8 b;

    public /* synthetic */ gq8(lq8 lq8Var, byte b) {
        this.a = b;
        this.b = lq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lq8 lq8Var = this.b;
        switch (b) {
            case 0:
                lq8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lq8Var.invalidate();
                break;
            case 1:
                lq8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = lq8Var.J + gl.M(28.0f);
                float M2 = lq8Var.K + gl.M(52.0f);
                float f = lq8Var.E;
                lq8Var.H = M - (M * f);
                lq8Var.I = M2 - (f * M2);
                lq8Var.invalidate();
                break;
            case 2:
                lq8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                jq8 jq8Var = lq8Var.c;
                jq8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M3 * lq8Var.F));
                jq8Var.requestLayout();
                break;
            default:
                lq8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lq8Var.e();
                break;
        }
    }
}
