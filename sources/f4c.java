// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f4c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4c b;

    public /* synthetic */ f4c(h4c h4cVar, byte b) {
        this.a = b;
        this.b = h4cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h4c h4cVar = this.b;
        switch (b) {
            case 0:
                zc zcVar = h4cVar.f;
                zcVar.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                zcVar.invalidate();
                break;
            default:
                h4cVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h4cVar.h();
                break;
        }
    }
}
