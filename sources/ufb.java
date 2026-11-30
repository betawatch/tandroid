// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ufb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ ufb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                jgb jgbVar = xfbVar.y0;
                jgbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.V();
                break;
            default:
                jgb jgbVar2 = xfbVar.y0;
                jgbVar2.X = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar2.V();
                break;
        }
    }
}
