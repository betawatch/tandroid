// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9a b;

    public /* synthetic */ r9a(u9a u9aVar, byte b) {
        this.a = b;
        this.b = u9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        u9a u9aVar = this.b;
        switch (b) {
            case 0:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                break;
            case 1:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                break;
            default:
                u9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9aVar.W.i0.invalidate();
                break;
        }
    }
}
