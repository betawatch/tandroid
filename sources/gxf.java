// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hxf b;

    public /* synthetic */ gxf(hxf hxfVar, byte b) {
        this.a = b;
        this.b = hxfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        hxf hxfVar = this.b;
        switch (b) {
            case 0:
                hxfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hxfVar.k.invalidate();
                if (hxfVar.n > 1.0f && hxfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(pm.M(12.0f), 0);
                    hxfVar.r = ofInt;
                    ofInt.addUpdateListener(new gxf(hxfVar, b2));
                    hxfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    hxfVar.r.start();
                    break;
                }
                break;
            case 1:
                hxfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hxfVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (hxfVar.i <= hxfVar.o / 2) {
                    intValue = -intValue;
                }
                hxfVar.p = intValue;
                hxfVar.k.invalidate();
                break;
        }
    }
}
