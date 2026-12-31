// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq8 b;

    public /* synthetic */ pq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.H2.getLayoutParams().height = pm.Y1(floatValue, sq8Var.I2[0].getHeight(), sq8Var.I2[1].getHeight());
                sq8Var.H2.requestLayout();
                break;
            default:
                sq8Var.A2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq8Var.c.invalidate();
                break;
        }
    }
}
