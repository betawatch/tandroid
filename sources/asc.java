// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class asc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ csc b;

    public /* synthetic */ asc(csc cscVar, byte b) {
        this.a = b;
        this.b = cscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        csc cscVar = this.b;
        switch (b) {
            case 0:
                cscVar.getClass();
                cscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                cscVar.U.c();
                break;
            case 1:
                cscVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cscVar.invalidate();
                cscVar.U.c();
                break;
            case 2:
                cscVar.getClass();
                cscVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                cscVar.U.c();
                break;
            case 3:
                cscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                break;
            case 4:
                cscVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                break;
            default:
                cscVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                cscVar.invalidate();
                break;
        }
    }
}
