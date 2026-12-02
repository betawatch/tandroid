// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6a b;

    public /* synthetic */ e6a(h6a h6aVar, byte b) {
        this.a = b;
        this.b = h6aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        h6a h6aVar = this.b;
        switch (b) {
            case 0:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
            case 1:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
            default:
                h6aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.W.i0.invalidate();
                break;
        }
    }
}
