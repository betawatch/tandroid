// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z09 b;

    public /* synthetic */ v09(z09 z09Var, byte b) {
        this.a = b;
        this.b = z09Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z09 z09Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z09Var.H2.getLayoutParams().height = cm.X1(floatValue, z09Var.I2[0].getHeight(), z09Var.I2[1].getHeight());
                z09Var.H2.requestLayout();
                break;
            default:
                z09Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z09Var.c.invalidate();
                break;
        }
    }
}
