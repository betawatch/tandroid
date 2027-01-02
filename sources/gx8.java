// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx8 b;

    public /* synthetic */ gx8(lx8 lx8Var, byte b) {
        this.a = b;
        this.b = lx8Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lx8 lx8Var = this.b;
        switch (b) {
            case 0:
                lx8Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx8Var.e();
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx8Var.U = floatValue;
                lx8Var.r.setUseGyroscope(floatValue);
                break;
        }
    }
}
