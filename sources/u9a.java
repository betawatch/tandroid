// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9a b;

    public /* synthetic */ u9a(x9a x9aVar, byte b) {
        this.a = b;
        this.b = x9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        x9a x9aVar = this.b;
        switch (b) {
            case 0:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                break;
            case 1:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                break;
            default:
                x9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9aVar.W.i0.invalidate();
                break;
        }
    }
}
