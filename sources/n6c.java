// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6c b;

    public /* synthetic */ n6c(p6c p6cVar, byte b) {
        this.a = b;
        this.b = p6cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        p6c p6cVar = this.b;
        switch (b) {
            case 0:
                p6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p6cVar.h();
                p6cVar.g();
                break;
            default:
                p6cVar.M = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                p6cVar.h.invalidate();
                break;
        }
    }
}
