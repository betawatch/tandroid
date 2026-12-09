// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8a b;

    public /* synthetic */ r8a(u8a u8aVar, byte b) {
        this.a = b;
        this.b = u8aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u8a u8aVar = this.b;
        switch (b) {
            case 0:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                break;
            case 1:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                break;
            default:
                u8aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u8aVar.W.i0.invalidate();
                break;
        }
    }
}
