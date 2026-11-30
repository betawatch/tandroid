// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5c b;

    public /* synthetic */ g5c(i5c i5cVar, byte b) {
        this.a = b;
        this.b = i5cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        i5c i5cVar = this.b;
        switch (b) {
            case 0:
                i5cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5cVar.h();
                i5cVar.g();
                break;
            default:
                i5cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                i5cVar.h.invalidate();
                break;
        }
    }
}
