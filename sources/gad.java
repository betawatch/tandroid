// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gad implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbd b;

    public /* synthetic */ gad(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                vbdVar.a1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                vbdVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vbdVar.j1();
                break;
        }
    }
}
