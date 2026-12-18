// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx b;

    public /* synthetic */ ox(rx rxVar, byte b) {
        this.a = b;
        this.b = rxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        rx rxVar = this.b;
        switch (b) {
            case 0:
                rxVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rxVar.c.invalidate();
                rxVar.u();
                rxVar.r();
                break;
            case 1:
                rxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rxVar.A();
                rxVar.u();
                rxVar.r();
                break;
            default:
                rxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!rxVar.n) {
                    rxVar.A();
                }
                rxVar.u();
                rxVar.r();
                break;
        }
    }
}
