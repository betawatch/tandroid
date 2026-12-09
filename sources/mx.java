// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px b;

    public /* synthetic */ mx(px pxVar, byte b) {
        this.a = b;
        this.b = pxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        px pxVar = this.b;
        switch (b) {
            case 0:
                pxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxVar.c.invalidate();
                pxVar.t();
                pxVar.r();
                break;
            case 1:
                pxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxVar.A();
                pxVar.t();
                pxVar.r();
                break;
            default:
                pxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!pxVar.n) {
                    pxVar.A();
                }
                pxVar.t();
                pxVar.r();
                break;
        }
    }
}
