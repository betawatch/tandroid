// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ m02(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.M1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                j22Var.H();
                j22Var.b.invalidate();
                break;
            case 2:
                j22Var.z3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j22Var.G(j22Var.o3.a);
                break;
            case 3:
                j22Var.w1();
                break;
            default:
                j22Var.w1();
                break;
        }
    }
}
