// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vn5 b;

    public /* synthetic */ sn5(vn5 vn5Var, byte b) {
        this.a = b;
        this.b = vn5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vn5 vn5Var = this.b;
        switch (b) {
            case 0:
                vn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn5Var.invalidate();
                break;
            default:
                vn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn5Var.c = floatValue;
                ul5 ul5Var = vn5Var.n0;
                ul5Var.t3.setAlpha(1.0f - floatValue);
                nk5 nk5Var = ul5Var.G1;
                nk5Var.setAlpha((1.0f - ul5Var.S3.c) * (nk5Var.getTag() != null ? 1.0f : 0.0f));
                ul5Var.u1(ul5Var.r2);
                vn5Var.j();
                break;
        }
    }
}
