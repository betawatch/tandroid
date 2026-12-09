// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ i12(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                f32Var.H();
                f32Var.b.invalidate();
                break;
            case 2:
                f32Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f32Var.G(f32Var.o3.a);
                break;
            case 3:
                f32Var.w1();
                break;
            default:
                f32Var.w1();
                break;
        }
    }
}
