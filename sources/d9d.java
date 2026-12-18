// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d9d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9d b;

    public /* synthetic */ d9d(f9d f9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        byte b2 = 2;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                f9dVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9dVar.k.invalidate();
                if (f9dVar.n > 1.0f && f9dVar.r == null) {
                    ValueAnimator ofInt = ValueAnimator.ofInt(cm.M(12.0f), 0);
                    f9dVar.r = ofInt;
                    ofInt.addUpdateListener(new d9d(f9dVar, b2));
                    f9dVar.r.setDuration(350 - valueAnimator.getCurrentPlayTime());
                    f9dVar.r.start();
                    break;
                }
                break;
            case 1:
                f9dVar.m = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                f9dVar.k.invalidate();
                break;
            default:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (f9dVar.i <= f9dVar.o / 2) {
                    intValue = -intValue;
                }
                f9dVar.p = intValue;
                f9dVar.k.invalidate();
                break;
        }
    }
}
