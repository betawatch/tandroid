// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rlb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ rlb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                gmb gmbVar = ulbVar.j0;
                gmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.V();
                break;
            default:
                gmb gmbVar2 = ulbVar.j0;
                gmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar2.V();
                break;
        }
    }
}
