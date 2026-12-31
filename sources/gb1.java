// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ gb1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nb1 nb1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb1Var.d0 = floatValue;
                nb1Var.b.setAlpha(1.0f - floatValue);
                if (nb1Var.b0 == 3) {
                    nb1Var.c.setAlpha(1.0f - nb1Var.d0);
                }
                nb1Var.w.setAlpha(1.0f - nb1Var.d0);
                nb1Var.y = (nb1Var.d0 * 0.25f) + 0.5f;
                nb1Var.fragmentView.invalidate();
                break;
            default:
                nb1Var.w.invalidate();
                break;
        }
    }
}
