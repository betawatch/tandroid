// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9a b;

    public /* synthetic */ s9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                break;
            case 1:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                break;
            default:
                v9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v9aVar.W.i0.invalidate();
                break;
        }
    }
}
