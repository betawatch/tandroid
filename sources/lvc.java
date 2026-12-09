// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lvc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ovc b;

    public /* synthetic */ lvc(ovc ovcVar, byte b) {
        this.a = b;
        this.b = ovcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ovc ovcVar = this.b;
        switch (b) {
            case 0:
                ovcVar.getClass();
                ovcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                break;
            case 1:
                ovcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                break;
            case 2:
                ovcVar.getClass();
                ovcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                ovcVar.U.c();
                break;
            case 3:
                ovcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                break;
            case 4:
                ovcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                break;
            default:
                ovcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ovcVar.invalidate();
                break;
        }
    }
}
