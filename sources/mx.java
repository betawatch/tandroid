// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                pxVar.u();
                pxVar.r();
                break;
            case 1:
                pxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxVar.A();
                pxVar.u();
                pxVar.r();
                break;
            default:
                pxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!pxVar.n) {
                    pxVar.A();
                }
                pxVar.u();
                pxVar.r();
                break;
        }
    }
}
