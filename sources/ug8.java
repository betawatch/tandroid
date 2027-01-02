// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ ug8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                wg8Var.getClass();
                wg8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg8Var.invalidate();
                break;
            default:
                wg8Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wg8Var.invalidate();
                break;
        }
    }
}
