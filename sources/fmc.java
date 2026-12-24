// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fmc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hmc b;

    public /* synthetic */ fmc(hmc hmcVar, byte b) {
        this.a = b;
        this.b = hmcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hmc hmcVar = this.b;
        switch (b) {
            case 0:
                hmcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hmcVar.h();
                hmcVar.g();
                break;
            default:
                hmcVar.P = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmcVar.h.invalidate();
                break;
        }
    }
}
