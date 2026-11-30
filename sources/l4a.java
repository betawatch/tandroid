// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4a b;

    public /* synthetic */ l4a(o4a o4aVar, byte b) {
        this.a = b;
        this.b = o4aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        o4a o4aVar = this.b;
        switch (b) {
            case 0:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                break;
            case 1:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                break;
            default:
                o4aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o4aVar.W.i0.invalidate();
                break;
        }
    }
}
