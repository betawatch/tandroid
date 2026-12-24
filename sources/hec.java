// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hec implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jec b;

    public /* synthetic */ hec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jecVar.h();
                jecVar.g();
                break;
            default:
                jecVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jecVar.h.invalidate();
                break;
        }
    }
}
