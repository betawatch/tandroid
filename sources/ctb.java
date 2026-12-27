// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ctb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ ctb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.Q0.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                nubVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                nubVar.v1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                nubVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                nubVar.w1.setAppearProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                nubVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nubVar.m();
                nubVar.r.invalidate();
                nubVar.n.invalidate();
                break;
        }
    }
}
