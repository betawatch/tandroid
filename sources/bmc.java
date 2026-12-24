// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bmc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dmc b;

    public /* synthetic */ bmc(dmc dmcVar, byte b) {
        this.a = b;
        this.b = dmcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dmc dmcVar = this.b;
        switch (b) {
            case 0:
                dd ddVar = dmcVar.f;
                ddVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ddVar.invalidate();
                break;
            default:
                dmcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dmcVar.h();
                break;
        }
    }
}
