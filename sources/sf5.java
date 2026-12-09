// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf5 b;

    public /* synthetic */ sf5(yf5 yf5Var, byte b) {
        this.a = b;
        this.b = yf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        yf5 yf5Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf5Var.a0 = floatValue;
                yf5Var.b0.setAlpha(floatValue);
                yf5Var.a.invalidate();
                break;
            default:
                uf5 uf5Var = yf5Var.a;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue2 < 0.5f) {
                    z = false;
                } else {
                    floatValue2 -= 1.0f;
                    z = true;
                }
                if (z && !yf5Var.I0) {
                    yf5Var.x0.setAlpha(1.0f);
                    yf5Var.I0 = true;
                    uf5Var.d.a();
                }
                float f = floatValue2 * 180.0f;
                yf5Var.x0.setRotationY(f);
                uf5Var.d.setRotationY(f);
                break;
        }
    }
}
