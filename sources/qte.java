// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qte implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tte b;

    public /* synthetic */ qte(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                tteVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tteVar.invalidate();
                break;
            case 1:
                tteVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                break;
            case 2:
                tteVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                break;
            default:
                tteVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tteVar.invalidate();
                break;
        }
    }
}
