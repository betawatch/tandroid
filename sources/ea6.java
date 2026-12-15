// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha6 b;
    public final /* synthetic */ ga6 c;

    public /* synthetic */ ea6(ha6 ha6Var, ga6 ga6Var, byte b) {
        this.a = b;
        this.b = ha6Var;
        this.c = ga6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ga6 ga6Var = this.c;
        ha6 ha6Var = this.b;
        switch (b) {
            case 0:
                ga6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha6Var.invalidate();
                break;
            default:
                ha6Var.getClass();
                ga6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ha6Var.invalidate();
                break;
        }
    }
}
