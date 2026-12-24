// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta6 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa6 b;
    public final /* synthetic */ va6 c;

    public /* synthetic */ ta6(wa6 wa6Var, va6 va6Var, byte b) {
        this.a = b;
        this.b = wa6Var;
        this.c = va6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        va6 va6Var = this.c;
        wa6 wa6Var = this.b;
        switch (b) {
            case 0:
                va6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wa6Var.invalidate();
                break;
            default:
                wa6Var.getClass();
                va6Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wa6Var.invalidate();
                break;
        }
    }
}
