// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ wl1 c;

    public /* synthetic */ fm1(wu1 wu1Var, wl1 wl1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = wl1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wl1 wl1Var = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.ja = pm.M(30.0f) * floatValue;
                wu1Var.W7();
                wl1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu1Var.ja = pm.M(30.0f) * floatValue2;
                wu1Var.W7();
                wu1Var.Y7();
                wl1Var.setAlpha(floatValue2);
                break;
        }
    }
}
