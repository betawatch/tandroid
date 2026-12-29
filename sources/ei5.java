// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi5 b;

    public /* synthetic */ ei5(hi5 hi5Var, byte b) {
        this.a = b;
        this.b = hi5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hi5 hi5Var = this.b;
        switch (b) {
            case 0:
                hi5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.invalidate();
                break;
            default:
                hi5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi5Var.c = floatValue;
                og5 og5Var = hi5Var.n0;
                og5Var.t3.setAlpha(1.0f - floatValue);
                a01 a01Var = og5Var.G1;
                a01Var.setAlpha((1.0f - og5Var.S3.c) * (a01Var.getTag() != null ? 1.0f : 0.0f));
                og5Var.u1(og5Var.r2);
                hi5Var.j();
                break;
        }
    }
}
