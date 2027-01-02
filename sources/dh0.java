// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dh0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh0 b;

    public /* synthetic */ dh0(gh0 gh0Var, byte b) {
        this.a = b;
        this.b = gh0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gh0 gh0Var = this.b;
        switch (b) {
            case 0:
                gh0Var.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh0Var.L = true;
                gh0Var.invalidate();
                break;
            case 1:
                gh0Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh0Var.L = true;
                gh0Var.invalidate();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gh0Var.z0 = floatValue;
                gh0Var.x0.setAlpha(floatValue);
                gh0Var.invalidate();
                break;
        }
    }
}
