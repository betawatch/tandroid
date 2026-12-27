// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bse implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ese b;

    public /* synthetic */ bse(ese eseVar, byte b) {
        this.a = b;
        this.b = eseVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ese eseVar = this.b;
        switch (b) {
            case 0:
                eseVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eseVar.invalidate();
                break;
            case 1:
                eseVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                eseVar.invalidate();
                break;
            case 2:
                eseVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                eseVar.invalidate();
                break;
            default:
                eseVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                eseVar.invalidate();
                break;
        }
    }
}
