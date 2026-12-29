// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;

    public /* synthetic */ fcb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.invalidate();
                break;
            case 1:
                icbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                icbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icbVar.invalidate();
                break;
        }
    }
}
