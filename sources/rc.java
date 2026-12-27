// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
