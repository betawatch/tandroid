// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pbd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rbd b;

    public /* synthetic */ pbd(rbd rbdVar, byte b) {
        this.a = b;
        this.b = rbdVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        rbd rbdVar = this.b;
        switch (b) {
            case 0:
                rbdVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rbdVar.k.invalidate();
                if (rbdVar.n > 1.0f && rbdVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cn.M(12.0f), 0);
                    rbdVar.r = ofInt;
                    ofInt.addUpdateListener(new pbd(rbdVar, b2));
                    rbdVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    rbdVar.r.start();
                    break;
                }
                break;
            case 1:
                rbdVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                rbdVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (rbdVar.i <= rbdVar.o / 2) {
                    intValue = -intValue;
                }
                rbdVar.p = intValue;
                rbdVar.k.invalidate();
                break;
        }
    }
}
