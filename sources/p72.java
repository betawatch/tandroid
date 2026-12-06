// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p72 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t72 b;

    public /* synthetic */ p72(t72 t72Var, byte b) {
        this.a = b;
        this.b = t72Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        t72 t72Var = this.b;
        switch (b) {
            case 0:
                t72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t72Var.invalidate();
                break;
            default:
                t72Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t72Var.invalidate();
                break;
        }
    }
}
