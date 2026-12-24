// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pba implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sba b;

    public /* synthetic */ pba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                break;
            case 1:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                break;
            default:
                sbaVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbaVar.U.i0.invalidate();
                break;
        }
    }
}
