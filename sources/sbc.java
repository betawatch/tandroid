// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sbc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubc b;

    public /* synthetic */ sbc(ubc ubcVar, byte b) {
        this.a = b;
        this.b = ubcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ubc ubcVar = this.b;
        switch (b) {
            case 0:
                ubcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ubcVar.h();
                ubcVar.g();
                break;
            default:
                ubcVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ubcVar.h.invalidate();
                break;
        }
    }
}
