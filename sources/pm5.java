// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm5 b;

    public /* synthetic */ pm5(sm5 sm5Var, byte b) {
        this.a = b;
        this.b = sm5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sm5 sm5Var = this.b;
        switch (b) {
            case 0:
                sm5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5Var.invalidate();
                break;
            default:
                sm5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm5Var.c = floatValue;
                rk5 rk5Var = sm5Var.n0;
                rk5Var.t3.setAlpha(1.0f - floatValue);
                kj5 kj5Var = rk5Var.G1;
                kj5Var.setAlpha((1.0f - rk5Var.S3.c) * (kj5Var.getTag() != null ? 1.0f : 0.0f));
                rk5Var.t1(rk5Var.r2);
                sm5Var.j();
                break;
        }
    }
}
