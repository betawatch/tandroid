// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e32 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ e32(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                a52Var.G();
                a52Var.b.invalidate();
                break;
            case 2:
                a52Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a52Var.F(a52Var.r3.a);
                break;
            case 3:
                a52Var.w1();
                break;
            default:
                a52Var.w1();
                break;
        }
    }
}
