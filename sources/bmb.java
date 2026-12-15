// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bmb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ emb b;

    public /* synthetic */ bmb(emb embVar, byte b) {
        this.a = b;
        this.b = embVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        emb embVar = this.b;
        switch (b) {
            case 0:
                qmb qmbVar = embVar.j0;
                qmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar.V();
                break;
            default:
                qmb qmbVar2 = embVar.j0;
                qmbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qmbVar2.V();
                break;
        }
    }
}
