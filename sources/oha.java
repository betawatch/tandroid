// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oha implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rha b;

    public /* synthetic */ oha(rha rhaVar, byte b) {
        this.a = b;
        this.b = rhaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rha rhaVar = this.b;
        switch (b) {
            case 0:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                break;
            case 1:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                break;
            default:
                rhaVar.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rhaVar.a0.l0.invalidate();
                break;
        }
    }
}
