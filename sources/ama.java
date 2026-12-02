// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ama implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zma b;
    public final /* synthetic */ foa c;

    public /* synthetic */ ama(foa foaVar, zma zmaVar, byte b) {
        this.a = b;
        this.c = foaVar;
        this.b = zmaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zma zmaVar = this.b;
        foa foaVar = this.c;
        switch (b) {
            case 0:
                foaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                break;
            default:
                foaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zmaVar.h.invalidate();
                break;
        }
    }
}
