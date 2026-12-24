// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix9 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx9 b;

    public /* synthetic */ ix9(lx9 lx9Var, byte b) {
        this.a = b;
        this.b = lx9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lx9 lx9Var = this.b;
        switch (b) {
            case 0:
                lx9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9Var.g();
                break;
            default:
                lx9Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lx9Var.g();
                break;
        }
    }
}
