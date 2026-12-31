// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;

    public /* synthetic */ jm1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.od();
                break;
            case 1:
                wu1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.W7();
                break;
            case 2:
                wu1Var.nb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.W7();
                break;
            case 3:
                wu1Var.B3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.od();
                break;
            default:
                wu1Var.j9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                st1 st1Var = wu1Var.q1;
                if (st1Var != null) {
                    st1Var.invalidate();
                    wu1Var.E0.invalidate();
                    break;
                }
                break;
        }
    }
}
