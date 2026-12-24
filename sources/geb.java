// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class geb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ geb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.invalidate();
                break;
            case 1:
                jebVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                jebVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.invalidate();
                break;
        }
    }
}
