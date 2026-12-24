// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc b;

    public /* synthetic */ rc(wc wcVar, byte b) {
        this.a = b;
        this.b = wcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wc wcVar = this.b;
        switch (b) {
            case 0:
                wcVar.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wcVar.invalidate();
                break;
            case 1:
                wcVar.f(valueAnimator);
                break;
            case 2:
                wcVar.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                wcVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
