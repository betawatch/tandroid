// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ead implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gad b;

    public /* synthetic */ ead(gad gadVar, byte b) {
        this.a = b;
        this.b = gadVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        gad gadVar = this.b;
        switch (b) {
            case 0:
                gadVar.getClass();
                gadVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                gadVar.a0.c();
                break;
            case 1:
                gadVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gadVar.invalidate();
                gadVar.a0.c();
                break;
            case 2:
                gadVar.getClass();
                gadVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                gadVar.a0.c();
                break;
            case 3:
                gadVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                break;
            case 4:
                gadVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                break;
            default:
                gadVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gadVar.invalidate();
                break;
        }
    }
}
