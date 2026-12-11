// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cvc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ evc b;

    public /* synthetic */ cvc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.getClass();
                evcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                evcVar.U.c();
                break;
            case 1:
                evcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                evcVar.invalidate();
                evcVar.U.c();
                break;
            case 2:
                evcVar.getClass();
                evcVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                evcVar.U.c();
                break;
            case 3:
                evcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                break;
            case 4:
                evcVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                break;
            default:
                evcVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                evcVar.invalidate();
                break;
        }
    }
}
