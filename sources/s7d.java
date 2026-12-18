// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u7d b;

    public /* synthetic */ s7d(u7d u7dVar, byte b) {
        this.a = b;
        this.b = u7dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u7d u7dVar = this.b;
        switch (b) {
            case 0:
                u7dVar.getClass();
                u7dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                break;
            case 1:
                u7dVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                break;
            case 2:
                u7dVar.getClass();
                u7dVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                u7dVar.a0.c();
                break;
            case 3:
                u7dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                break;
            case 4:
                u7dVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                break;
            default:
                u7dVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                u7dVar.invalidate();
                break;
        }
    }
}
