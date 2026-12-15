// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jcb b;

    public /* synthetic */ gcb(jcb jcbVar, byte b) {
        this.a = b;
        this.b = jcbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jcb jcbVar = this.b;
        switch (b) {
            case 0:
                jcbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcbVar.invalidate();
                break;
            case 1:
                jcbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                jcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcbVar.invalidate();
                break;
        }
    }
}
