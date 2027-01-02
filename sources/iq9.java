// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq9 b;

    public /* synthetic */ iq9(vq9 vq9Var, byte b) {
        this.a = b;
        this.b = vq9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                vq9Var.A0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sja sjaVar = vq9Var.I;
                if (sjaVar.getTitleTextView() != null) {
                    sjaVar.getTitleTextView().invalidate();
                    break;
                }
                break;
            case 2:
                vq9Var.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                vq9Var.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq9Var.f.requestLayout();
                break;
        }
    }
}
