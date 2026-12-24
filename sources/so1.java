// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ so1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.hd();
                break;
            case 1:
                yx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.T7();
                break;
            case 2:
                yx1Var.mb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.T7();
                break;
            case 3:
                yx1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx1Var.hd();
                break;
            default:
                yx1Var.i9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lw1 lw1Var = yx1Var.q1;
                if (lw1Var != null) {
                    lw1Var.invalidate();
                    yx1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
