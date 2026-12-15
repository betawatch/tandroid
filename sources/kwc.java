// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lwc b;

    public /* synthetic */ kwc(lwc lwcVar, byte b) {
        this.a = b;
        this.b = lwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lwc lwcVar = this.b;
        switch (b) {
            case 0:
                lwcVar.getClass();
                lwcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwcVar.a(lwcVar.S, lwcVar.T);
                break;
            default:
                lwcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwcVar.invalidate();
                break;
        }
    }
}
