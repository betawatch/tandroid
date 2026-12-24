// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta b;
    public final /* synthetic */ c83 c;

    public /* synthetic */ sa(ta taVar, c83 c83Var, byte b) {
        this.a = b;
        this.b = taVar;
        this.c = c83Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c83 c83Var = this.c;
        ta taVar = this.b;
        switch (b) {
            case 0:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                c83Var.invalidate();
                break;
            default:
                taVar.f = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                c83Var.invalidate();
                break;
        }
    }
}
