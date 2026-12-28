// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ c12(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                v22Var.F();
                v22Var.b.invalidate();
                break;
            case 2:
                v22Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v22Var.E(v22Var.r3.a);
                break;
            case 3:
                v22Var.w1();
                break;
            default:
                v22Var.w1();
                break;
        }
    }
}
