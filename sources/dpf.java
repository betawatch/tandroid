// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epf b;

    public /* synthetic */ dpf(epf epfVar, byte b) {
        this.a = b;
        this.b = epfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        epf epfVar = this.b;
        switch (b) {
            case 0:
                epfVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                epfVar.k.invalidate();
                if (epfVar.n > 1.0f && epfVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(nm.M(12.0f), 0);
                    epfVar.r = ofInt;
                    ofInt.addUpdateListener(new dpf(epfVar, b2));
                    epfVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    epfVar.r.start();
                    break;
                }
                break;
            case 1:
                epfVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                epfVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (epfVar.i <= epfVar.o / 2) {
                    intValue = -intValue;
                }
                epfVar.p = intValue;
                epfVar.k.invalidate();
                break;
        }
    }
}
