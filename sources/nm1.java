// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ em1 c;

    public /* synthetic */ nm1(bw1 bw1Var, em1 em1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = em1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        em1 em1Var = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Z9 = ol.M(30.0f) * floatValue;
                bw1Var.N7();
                em1Var.setAlpha(floatValue);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bw1Var.Z9 = ol.M(30.0f) * floatValue2;
                bw1Var.N7();
                bw1Var.P7();
                em1Var.setAlpha(floatValue2);
                break;
        }
    }
}
