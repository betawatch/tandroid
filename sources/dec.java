// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dec implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fec b;

    public /* synthetic */ dec(fec fecVar, byte b) {
        this.a = b;
        this.b = fecVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fec fecVar = this.b;
        switch (b) {
            case 0:
                es1 es1Var = fecVar.f;
                es1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                es1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                es1Var.invalidate();
                break;
            default:
                fecVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fecVar.h();
                break;
        }
    }
}
