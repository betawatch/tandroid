// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lsc b;

    public /* synthetic */ isc(lsc lscVar, byte b) {
        this.a = b;
        this.b = lscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        lsc lscVar = this.b;
        switch (b) {
            case 0:
                lscVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lscVar.invalidate();
                break;
            case 1:
                lscVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                break;
            case 2:
                lscVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                break;
            default:
                lscVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                lscVar.invalidate();
                break;
        }
    }
}
