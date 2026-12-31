// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf5 b;

    public /* synthetic */ gf5(jf5 jf5Var, byte b) {
        this.a = b;
        this.b = jf5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jf5 jf5Var = this.b;
        switch (b) {
            case 0:
                jf5Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf5Var.invalidate();
                break;
            default:
                jf5Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf5Var.c = floatValue;
                rd5 rd5Var = jf5Var.n0;
                rd5Var.t3.setAlpha(1.0f - floatValue);
                pz0 pz0Var = rd5Var.G1;
                pz0Var.setAlpha((1.0f - rd5Var.S3.c) * (pz0Var.getTag() != null ? 1.0f : 0.0f));
                rd5Var.u1(rd5Var.r2);
                jf5Var.j();
                break;
        }
    }
}
