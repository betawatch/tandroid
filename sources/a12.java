// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x22 b;

    public /* synthetic */ a12(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                x22Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                x22Var.H();
                x22Var.b.invalidate();
                break;
            case 2:
                x22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x22Var.F(x22Var.o3.a);
                break;
            case 3:
                x22Var.w1();
                break;
            default:
                x22Var.w1();
                break;
        }
    }
}
