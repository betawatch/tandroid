// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lqb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nqb b;

    public /* synthetic */ lqb(nqb nqbVar, byte b) {
        this.a = b;
        this.b = nqbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        nqb nqbVar = this.b;
        switch (b) {
            case 0:
                nqbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                break;
            case 1:
                nqbVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                break;
            case 2:
                nqbVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.invalidate();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.s = floatValue;
                nqbVar.x = (int) ((nqbVar.h * floatValue) + 0.0f);
                nqbVar.invalidate();
                break;
            default:
                nqbVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nqbVar.y = nqbVar.r + ((int) Math.ceil((nqbVar.n - r0) * r4));
                nqbVar.invalidate();
                break;
        }
    }
}
