// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ f12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                b32Var.H();
                b32Var.b.invalidate();
                break;
            case 2:
                b32Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32Var.G(b32Var.o3.a);
                break;
            case 3:
                b32Var.w1();
                break;
            default:
                b32Var.w1();
                break;
        }
    }
}
