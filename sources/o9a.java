// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o9a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r9a b;

    public /* synthetic */ o9a(r9a r9aVar, byte b) {
        this.a = b;
        this.b = r9aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r9a r9aVar = this.b;
        switch (b) {
            case 0:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                break;
            case 1:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                break;
            default:
                r9aVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.W.i0.invalidate();
                break;
        }
    }
}
