// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class szc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i1d b;

    public /* synthetic */ szc(i1d i1dVar, byte b) {
        this.a = b;
        this.b = i1dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i1d i1dVar = this.b;
        switch (b) {
            case 0:
                i1dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                i1dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i1dVar.c1();
                break;
        }
    }
}
