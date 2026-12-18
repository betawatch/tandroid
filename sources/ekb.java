// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ekb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hkb b;

    public /* synthetic */ ekb(hkb hkbVar, byte b) {
        this.a = b;
        this.b = hkbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                hkbVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hkbVar.invalidate();
                break;
            case 1:
                hkbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                hkbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hkbVar.invalidate();
                break;
        }
    }
}
