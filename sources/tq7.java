// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;

    public /* synthetic */ tq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr7Var.b2();
                break;
            default:
                rr7Var.n1();
                break;
        }
    }
}
