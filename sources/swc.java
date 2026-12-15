// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ twc b;

    public /* synthetic */ swc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                twcVar.getClass();
                twcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.a(twcVar.S, twcVar.T);
                break;
            default:
                twcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                twcVar.invalidate();
                break;
        }
    }
}
