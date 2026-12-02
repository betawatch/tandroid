// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ rm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Tc();
                break;
            case 1:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                break;
            case 2:
                bw1Var.db = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.N7();
                break;
            case 3:
                bw1Var.x3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Tc();
                break;
            default:
                bw1Var.c9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    pu1Var.invalidate();
                    bw1Var.A0.invalidate();
                    break;
                }
                break;
        }
    }
}
