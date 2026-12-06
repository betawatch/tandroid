// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs8 b;

    public /* synthetic */ cs8(gs8 gs8Var, byte b) {
        this.a = b;
        this.b = gs8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gs8 gs8Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs8Var.E2.getLayoutParams().height = ul.W1(floatValue, gs8Var.F2[0].getHeight(), gs8Var.F2[1].getHeight());
                gs8Var.E2.requestLayout();
                break;
            default:
                gs8Var.x2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs8Var.c.invalidate();
                break;
        }
    }
}
