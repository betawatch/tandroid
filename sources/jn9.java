// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class jn9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ jn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn9Var.A0();
                yn9Var.Q.setTranslationX(ul.W1(yn9Var.J, yn9Var.H[0] - yn9Var.I[0], 0));
                yn9Var.Q.setTranslationY(ul.W1(yn9Var.J, yn9Var.H[1] - yn9Var.I[1], 0));
                yn9Var.P.invalidate();
                break;
            default:
                yn9Var.R0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn9Var.c0();
                break;
        }
    }
}
