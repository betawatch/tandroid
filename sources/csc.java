// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class csc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esc b;

    public /* synthetic */ csc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        esc escVar = this.b;
        switch (b) {
            case 0:
                escVar.getClass();
                escVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                escVar.U.c();
                break;
            case 1:
                escVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                escVar.invalidate();
                escVar.U.c();
                break;
            case 2:
                escVar.getClass();
                escVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                escVar.U.c();
                break;
            case 3:
                escVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                break;
            case 4:
                escVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                break;
            default:
                escVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                escVar.invalidate();
                break;
        }
    }
}
