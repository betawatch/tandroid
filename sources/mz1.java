// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ mz1(f12 f12Var, byte b) {
        this.a = b;
        this.b = f12Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                f12Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                f12Var.F();
                f12Var.b.invalidate();
                break;
            case 2:
                f12Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f12Var.E(f12Var.r3.a);
                break;
            case 3:
                f12Var.w1();
                break;
            default:
                f12Var.w1();
                break;
        }
    }
}
