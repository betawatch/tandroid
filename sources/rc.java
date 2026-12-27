// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
