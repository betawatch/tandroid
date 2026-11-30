// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw b;

    public /* synthetic */ pw(sw swVar, byte b) {
        this.a = b;
        this.b = swVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sw swVar = this.b;
        switch (b) {
            case 0:
                swVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swVar.c.invalidate();
                swVar.u();
                swVar.r();
                break;
            case 1:
                swVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swVar.A();
                swVar.u();
                swVar.r();
                break;
            default:
                swVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!swVar.n) {
                    swVar.A();
                }
                swVar.u();
                swVar.r();
                break;
        }
    }
}
