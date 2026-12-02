// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class it8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt8 b;

    public /* synthetic */ it8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                nt8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt8Var.invalidate();
                break;
            case 1:
                nt8Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = nt8Var.J + ol.M(28.0f);
                float M2 = nt8Var.K + ol.M(52.0f);
                float f = nt8Var.E;
                nt8Var.H = M - (M * f);
                nt8Var.I = M2 - (f * M2);
                nt8Var.invalidate();
                break;
            case 2:
                nt8Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M3 = (ol.q.x - ol.M(36.0f)) - ol.M(52.0f);
                lt8 lt8Var = nt8Var.c;
                lt8Var.getLayoutParams().width = ol.M(52.0f) + ((int) (M3 * nt8Var.F));
                lt8Var.requestLayout();
                break;
            default:
                nt8Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt8Var.e();
                break;
        }
    }
}
