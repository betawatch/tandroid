// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rnf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tnf b;

    public /* synthetic */ rnf(tnf tnfVar, byte b) {
        this.a = b;
        this.b = tnfVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tnf tnfVar = this.b;
        switch (b) {
            case 0:
                tnfVar.getClass();
                tnfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                break;
            case 1:
                tnfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                break;
            case 2:
                tnfVar.getClass();
                tnfVar.L = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                tnfVar.a0.c();
                break;
            case 3:
                tnfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                break;
            case 4:
                tnfVar.J = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                break;
            default:
                tnfVar.I = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                tnfVar.invalidate();
                break;
        }
    }
}
