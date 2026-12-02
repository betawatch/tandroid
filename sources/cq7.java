// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq7 b;

    public /* synthetic */ cq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xq7Var.x1();
                break;
            default:
                xq7Var.Q0();
                break;
        }
    }
}
