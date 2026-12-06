// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dwc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fwc b;

    public /* synthetic */ dwc(fwc fwcVar, byte b) {
        this.a = b;
        this.b = fwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        fwc fwcVar = this.b;
        switch (b) {
            case 0:
                fwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fwcVar.k.invalidate();
                if (fwcVar.n > 1.0f && fwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(ul.M(12.0f), 0);
                    fwcVar.r = ofInt;
                    ofInt.addUpdateListener(new dwc(fwcVar, b2));
                    fwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    fwcVar.r.start();
                    break;
                }
                break;
            case 1:
                fwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                fwcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (fwcVar.i <= fwcVar.o / 2) {
                    intValue = -intValue;
                }
                fwcVar.p = intValue;
                fwcVar.k.invalidate();
                break;
        }
    }
}
