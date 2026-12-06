// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pg0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg0 b;

    public /* synthetic */ pg0(sg0 sg0Var, byte b) {
        this.a = b;
        this.b = sg0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sg0 sg0Var = this.b;
        switch (b) {
            case 0:
                sg0Var.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.I = true;
                sg0Var.invalidate();
                break;
            case 1:
                sg0Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.I = true;
                sg0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0Var.w0 = floatValue;
                sg0Var.u0.setAlpha(floatValue);
                sg0Var.invalidate();
                break;
        }
    }
}
