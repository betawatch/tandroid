// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tcd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ied b;

    public /* synthetic */ tcd(ied iedVar, byte b) {
        this.a = b;
        this.b = iedVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ied iedVar = this.b;
        switch (b) {
            case 0:
                iedVar.a1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                iedVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iedVar.j1();
                break;
        }
    }
}
