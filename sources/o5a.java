// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;

    public /* synthetic */ o5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r5a r5aVar = this.b;
        switch (b) {
            case 0:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                break;
            case 1:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                break;
            default:
                r5aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r5aVar.W.i0.invalidate();
                break;
        }
    }
}
