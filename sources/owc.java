// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class owc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qwc b;

    public /* synthetic */ owc(qwc qwcVar, byte b) {
        this.a = b;
        this.b = qwcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        qwc qwcVar = this.b;
        switch (b) {
            case 0:
                qwcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qwcVar.k.invalidate();
                if (qwcVar.n > 1.0f && qwcVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(am.M(12.0f), 0);
                    qwcVar.r = ofInt;
                    ofInt.addUpdateListener(new owc(qwcVar, b2));
                    qwcVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    qwcVar.r.start();
                    break;
                }
                break;
            case 1:
                qwcVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                qwcVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (qwcVar.i <= qwcVar.o / 2) {
                    intValue = -intValue;
                }
                qwcVar.p = intValue;
                qwcVar.k.invalidate();
                break;
        }
    }
}
