// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g61 b;

    public /* synthetic */ e61(g61 g61Var, byte b) {
        this.a = b;
        this.b = g61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g61 g61Var = this.b;
        switch (b) {
            case 0:
                g61Var.U = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                g61Var.invalidate();
                break;
            case 1:
                g61Var.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                break;
            case 2:
                g61Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                break;
            case 3:
                g61Var.getClass();
                g61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                break;
            default:
                g61Var.getClass();
                g61Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g61Var.invalidate();
                break;
        }
    }
}
