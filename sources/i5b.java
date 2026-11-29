// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5b implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5b b;

    public /* synthetic */ i5b(l5b l5bVar, byte b) {
        this.a = b;
        this.b = l5bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l5b l5bVar = this.b;
        switch (b) {
            case 0:
                l5bVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5bVar.invalidate();
                break;
            case 1:
                l5bVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                l5bVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5bVar.invalidate();
                break;
        }
    }
}
