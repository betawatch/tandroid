// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt9 b;

    public /* synthetic */ ot9(rt9 rt9Var, byte b) {
        this.a = b;
        this.b = rt9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rt9 rt9Var = this.b;
        switch (b) {
            case 0:
                rt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt9Var.g();
                break;
            default:
                rt9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rt9Var.g();
                break;
        }
    }
}
