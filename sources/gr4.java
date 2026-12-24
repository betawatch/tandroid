// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir4 b;

    public /* synthetic */ gr4(ir4 ir4Var, byte b) {
        this.a = b;
        this.b = ir4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ir4 ir4Var = this.b;
        switch (b) {
            case 0:
                ir4Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                break;
            case 1:
                ir4Var.getClass();
                ir4Var.w = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ir4Var.invalidate();
                break;
            default:
                ir4Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir4Var.invalidate();
                break;
        }
    }
}
