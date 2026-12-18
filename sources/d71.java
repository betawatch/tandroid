// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d71 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f71 b;

    public /* synthetic */ d71(f71 f71Var, byte b) {
        this.a = b;
        this.b = f71Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f71 f71Var = this.b;
        switch (b) {
            case 0:
                f71Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                f71Var.invalidate();
                break;
            case 1:
                f71Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                break;
            case 2:
                f71Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                break;
            case 3:
                f71Var.getClass();
                f71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                break;
            default:
                f71Var.getClass();
                f71Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f71Var.invalidate();
                break;
        }
    }
}
