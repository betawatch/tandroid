// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uka implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;
    public final /* synthetic */ yma c;

    public /* synthetic */ uka(yma ymaVar, tla tlaVar, byte b) {
        this.a = b;
        this.c = ymaVar;
        this.b = tlaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tla tlaVar = this.b;
        yma ymaVar = this.c;
        switch (b) {
            case 0:
                ymaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tlaVar.h.invalidate();
                break;
            default:
                ymaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tlaVar.h.invalidate();
                break;
        }
    }
}
