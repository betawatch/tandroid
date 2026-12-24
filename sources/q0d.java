// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s0d b;

    public /* synthetic */ q0d(s0d s0dVar, byte b) {
        this.a = b;
        this.b = s0dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        s0d s0dVar = this.b;
        switch (b) {
            case 0:
                s0dVar.getClass();
                s0dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                break;
            case 1:
                s0dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                break;
            case 2:
                s0dVar.getClass();
                s0dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                s0dVar.U.c();
                break;
            case 3:
                s0dVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                break;
            case 4:
                s0dVar.G = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                break;
            default:
                s0dVar.F = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                s0dVar.invalidate();
                break;
        }
    }
}
