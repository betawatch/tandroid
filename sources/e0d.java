// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0d b;

    public /* synthetic */ e0d(f0d f0dVar, byte b) {
        this.a = b;
        this.b = f0dVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f0d f0dVar = this.b;
        switch (b) {
            case 0:
                f0dVar.getClass();
                f0dVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0dVar.a(f0dVar.S, f0dVar.T);
                break;
            default:
                f0dVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0dVar.invalidate();
                break;
        }
    }
}
