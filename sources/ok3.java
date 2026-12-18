// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ ok3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.Y3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                break;
            case 1:
                yk3Var.Z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                break;
            default:
                yk3Var.B4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk3Var.invalidate();
                break;
        }
    }
}
