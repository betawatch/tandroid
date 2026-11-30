// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jtc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zuc b;

    public /* synthetic */ jtc(zuc zucVar, byte b) {
        this.a = b;
        this.b = zucVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zuc zucVar = this.b;
        switch (b) {
            case 0:
                zucVar.R0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                zucVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zucVar.a1();
                break;
        }
    }
}
