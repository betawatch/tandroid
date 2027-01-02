// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd5 b;

    public /* synthetic */ kd5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5Var.invalidate();
                break;
            default:
                nd5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd5Var.c = floatValue;
                vb5 vb5Var = nd5Var.n0;
                vb5Var.t3.setAlpha(1.0f - floatValue);
                kz0 kz0Var = vb5Var.G1;
                kz0Var.setAlpha((1.0f - vb5Var.S3.c) * (kz0Var.getTag() != null ? 1.0f : 0.0f));
                vb5Var.u1(vb5Var.r2);
                nd5Var.j();
                break;
        }
    }
}
