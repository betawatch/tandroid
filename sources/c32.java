// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c32 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;

    public /* synthetic */ c32(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                y42Var.G();
                y42Var.b.invalidate();
                break;
            case 2:
                y42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y42Var.F(y42Var.r3.a);
                break;
            case 3:
                y42Var.w1();
                break;
            default:
                y42Var.w1();
                break;
        }
    }
}
