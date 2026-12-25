// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ had b;

    public /* synthetic */ fad(had hadVar, byte b) {
        this.a = b;
        this.b = hadVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        had hadVar = this.b;
        switch (b) {
            case 0:
                hadVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hadVar.k.invalidate();
                if (hadVar.n > 1.0f && hadVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cn.M(12.0f), 0);
                    hadVar.r = ofInt;
                    ofInt.addUpdateListener(new fad(hadVar, b2));
                    hadVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    hadVar.r.start();
                    break;
                }
                break;
            case 1:
                hadVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                hadVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (hadVar.i <= hadVar.o / 2) {
                    intValue = -intValue;
                }
                hadVar.p = intValue;
                hadVar.k.invalidate();
                break;
        }
    }
}
