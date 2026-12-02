// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
