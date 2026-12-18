// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t82 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x82 b;

    public /* synthetic */ t82(x82 x82Var, byte b) {
        this.a = b;
        this.b = x82Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x82Var.invalidate();
                break;
            default:
                x82Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x82Var.invalidate();
                break;
        }
    }
}
