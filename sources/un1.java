// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ un1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.A3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.bd();
                break;
            case 1:
                zw1Var.kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.R7();
                break;
            case 2:
                zw1Var.kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.R7();
                break;
            case 3:
                zw1Var.A3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw1Var.bd();
                break;
            default:
                zw1Var.g9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv1 nv1Var = zw1Var.p1;
                if (nv1Var != null) {
                    nv1Var.invalidate();
                    zw1Var.D0.invalidate();
                    break;
                }
                break;
        }
    }
}
