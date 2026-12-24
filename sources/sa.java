// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
