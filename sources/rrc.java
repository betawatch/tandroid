// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rrc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ src b;

    public /* synthetic */ rrc(src srcVar, byte b) {
        this.a = b;
        this.b = srcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        src srcVar = this.b;
        switch (b) {
            case 0:
                srcVar.getClass();
                srcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.a(srcVar.S, srcVar.T);
                break;
            default:
                srcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                srcVar.invalidate();
                break;
        }
    }
}
