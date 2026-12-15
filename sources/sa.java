// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta b;
    public final /* synthetic */ h83 c;

    public /* synthetic */ sa(ta taVar, h83 h83Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = h83Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h83 h83Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h83Var.invalidate();
                break;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h83Var.invalidate();
                break;
        }
    }
}
