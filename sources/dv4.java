// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fv4 b;

    public /* synthetic */ dv4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fv4 fv4Var = this.b;
        switch (b) {
            case 0:
                fv4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv4Var.invalidate();
                break;
            case 1:
                fv4Var.getClass();
                fv4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fv4Var.invalidate();
                break;
            default:
                fv4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv4Var.invalidate();
                break;
        }
    }
}
