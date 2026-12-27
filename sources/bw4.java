// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw4 b;

    public /* synthetic */ bw4(dw4 dw4Var, byte b) {
        this.a = b;
        this.b = dw4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dw4 dw4Var = this.b;
        switch (b) {
            case 0:
                dw4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw4Var.invalidate();
                break;
            case 1:
                dw4Var.getClass();
                dw4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dw4Var.invalidate();
                break;
            default:
                dw4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw4Var.invalidate();
                break;
        }
    }
}
