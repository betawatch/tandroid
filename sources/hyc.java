// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hyc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyc b;

    public /* synthetic */ hyc(jyc jycVar, byte b) {
        this.a = b;
        this.b = jycVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        jyc jycVar = this.b;
        switch (b) {
            case 0:
                jycVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jycVar.k.invalidate();
                if (jycVar.n > 1.0f && jycVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(bm.M(12.0f), 0);
                    jycVar.r = ofInt;
                    ofInt.addUpdateListener(new hyc(jycVar, b2));
                    jycVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    jycVar.r.start();
                    break;
                }
                break;
            case 1:
                jycVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                jycVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (jycVar.i <= jycVar.o / 2) {
                    intValue = -intValue;
                }
                jycVar.p = intValue;
                jycVar.k.invalidate();
                break;
        }
    }
}
