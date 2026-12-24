// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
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
                embVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                embVar.invalidate();
                break;
            case 1:
                embVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                embVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                embVar.invalidate();
                break;
        }
    }
}
