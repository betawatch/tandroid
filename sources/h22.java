// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h22 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ h22(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.P1.invalidate();
                break;
            case 1:
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                d42Var.F();
                d42Var.b.invalidate();
                break;
            case 2:
                d42Var.C3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d42Var.E(d42Var.r3.a);
                break;
            case 3:
                d42Var.w1();
                break;
            default:
                d42Var.w1();
                break;
        }
    }
}
