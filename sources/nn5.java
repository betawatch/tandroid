// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn5 b;

    public /* synthetic */ nn5(qn5 qn5Var, byte b) {
        this.a = b;
        this.b = qn5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qn5 qn5Var = this.b;
        switch (b) {
            case 0:
                qn5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn5Var.invalidate();
                break;
            default:
                qn5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn5Var.c = floatValue;
                pl5 pl5Var = qn5Var.n0;
                pl5Var.t3.setAlpha(1.0f - floatValue);
                ik5 ik5Var = pl5Var.G1;
                ik5Var.setAlpha((1.0f - pl5Var.S3.c) * (ik5Var.getTag() != null ? 1.0f : 0.0f));
                pl5Var.u1(pl5Var.r2);
                qn5Var.j();
                break;
        }
    }
}
