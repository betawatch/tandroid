// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eh0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh0 b;

    public /* synthetic */ eh0(hh0 hh0Var, byte b) {
        this.a = b;
        this.b = hh0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hh0 hh0Var = this.b;
        switch (b) {
            case 0:
                hh0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.L = true;
                hh0Var.invalidate();
                break;
            case 1:
                hh0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.L = true;
                hh0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh0Var.z0 = floatValue;
                hh0Var.x0.setAlpha(floatValue);
                hh0Var.invalidate();
                break;
        }
    }
}
