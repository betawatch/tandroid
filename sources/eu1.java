// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi7 b;

    public /* synthetic */ eu1(gi7 gi7Var, byte b) {
        this.a = b;
        this.b = gi7Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gi7 gi7Var = this.b;
        switch (b) {
            case 0:
                gi7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                gi7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                gi7Var.u(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
