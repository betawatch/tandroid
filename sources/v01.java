// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v01 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c11 b;

    public /* synthetic */ v01(c11 c11Var, byte b) {
        this.a = b;
        this.b = c11Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c11 c11Var = this.b;
        switch (b) {
            case 0:
                c11Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11Var.invalidate();
                break;
            case 1:
                c11Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                c11Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c11Var.invalidate();
                break;
        }
    }
}
