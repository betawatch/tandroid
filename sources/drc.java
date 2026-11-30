// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class drc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ grc b;

    public /* synthetic */ drc(grc grcVar, byte b) {
        this.a = b;
        this.b = grcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        grc grcVar = this.b;
        switch (b) {
            case 0:
                grcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                grcVar.invalidate();
                break;
            case 1:
                grcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                break;
            case 2:
                grcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                break;
            default:
                grcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                grcVar.invalidate();
                break;
        }
    }
}
