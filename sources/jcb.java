// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcb b;

    public /* synthetic */ jcb(mcb mcbVar, byte b) {
        this.a = b;
        this.b = mcbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mcb mcbVar = this.b;
        switch (b) {
            case 0:
                mcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcbVar.invalidate();
                break;
            case 1:
                mcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                mcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcbVar.invalidate();
                break;
        }
    }
}
