// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te5 b;

    public /* synthetic */ oe5(te5 te5Var, byte b) {
        this.a = b;
        this.b = te5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        te5 te5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te5Var.a0 = floatValue;
                te5Var.b0.setAlpha(floatValue);
                te5Var.a.invalidate();
                break;
            default:
                pe5 pe5Var = te5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !te5Var.I0) {
                    te5Var.x0.setAlpha(1.0f);
                    te5Var.I0 = true;
                    pe5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                te5Var.x0.setRotationY(f);
                pe5Var.d.setRotationY(f);
                break;
        }
    }
}
