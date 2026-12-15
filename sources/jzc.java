// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jzc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0d b;

    public /* synthetic */ jzc(z0d z0dVar, byte b) {
        this.a = b;
        this.b = z0dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        z0d z0dVar = this.b;
        switch (b) {
            case 0:
                z0dVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                z0dVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z0dVar.c1();
                break;
        }
    }
}
