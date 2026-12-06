// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ob8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ ob8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.h2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd8Var.invalidate();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dd8Var.T2 = floatValue;
                dd8Var.R2.setTransitionProgress(floatValue);
                break;
            default:
                dd8Var.x0(valueAnimator);
                break;
        }
    }
}
