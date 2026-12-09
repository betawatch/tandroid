// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class svc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vvc b;

    public /* synthetic */ svc(vvc vvcVar, byte b) {
        this.a = b;
        this.b = vvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vvc vvcVar = this.b;
        switch (b) {
            case 0:
                vvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vvcVar.invalidate();
                break;
            case 1:
                vvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                break;
            case 2:
                vvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                break;
            default:
                vvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vvcVar.invalidate();
                break;
        }
    }
}
