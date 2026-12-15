// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class obc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbc b;

    public /* synthetic */ obc(qbc qbcVar, byte b) {
        this.a = b;
        this.b = qbcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qbc qbcVar = this.b;
        switch (b) {
            case 0:
                qbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qbcVar.h();
                qbcVar.g();
                break;
            default:
                qbcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                qbcVar.h.invalidate();
                break;
        }
    }
}
