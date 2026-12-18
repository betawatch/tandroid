// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy8 b;

    public /* synthetic */ ry8(uy8 uy8Var, byte b) {
        this.a = b;
        this.b = uy8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uy8 uy8Var = this.b;
        switch (b) {
            case 0:
                uy8Var.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy8Var.c(true);
                break;
            default:
                uy8Var.getClass();
                uy8Var.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy8Var.c(true);
                break;
        }
    }
}
