// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e61 b;

    public /* synthetic */ c61(e61 e61Var, byte b) {
        this.a = b;
        this.b = e61Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        e61 e61Var = this.b;
        switch (b) {
            case 0:
                e61Var.a0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                e61Var.invalidate();
                break;
            case 1:
                e61Var.g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.invalidate();
                break;
            case 2:
                e61Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.invalidate();
                break;
            case 3:
                e61Var.getClass();
                e61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.invalidate();
                break;
            default:
                e61Var.getClass();
                e61Var.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.invalidate();
                break;
        }
    }
}
