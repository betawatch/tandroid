// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class anb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ anb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.d1.m();
                break;
            default:
                xnbVar.n0();
                break;
        }
    }
}
