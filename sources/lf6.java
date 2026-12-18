// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ of6 b;
    public final /* synthetic */ nf6 c;

    public /* synthetic */ lf6(of6 of6Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.b = of6Var;
        this.c = nf6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nf6 nf6Var = this.c;
        of6 of6Var = this.b;
        switch (b) {
            case 0:
                nf6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of6Var.invalidate();
                break;
            default:
                of6Var.getClass();
                nf6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of6Var.invalidate();
                break;
        }
    }
}
