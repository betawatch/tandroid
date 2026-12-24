// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gf8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ gf8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                vg8Var.i2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg8Var.U2 = floatValue;
                vg8Var.S2.setTransitionProgress(floatValue);
                break;
            default:
                vg8Var.x0(valueAnimator);
                break;
        }
    }
}
