// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class avc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvc b;

    public /* synthetic */ avc(bvc bvcVar, byte b) {
        this.a = b;
        this.b = bvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bvc bvcVar = this.b;
        switch (b) {
            case 0:
                bvcVar.getClass();
                bvcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.a(bvcVar.S, bvcVar.T);
                break;
            default:
                bvcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.invalidate();
                break;
        }
    }
}
