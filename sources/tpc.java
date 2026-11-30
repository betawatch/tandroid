// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpc b;

    public /* synthetic */ tpc(wpc wpcVar, byte b) {
        this.a = b;
        this.b = wpcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wpc wpcVar = this.b;
        switch (b) {
            case 0:
                wpcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wpcVar.invalidate();
                break;
            case 1:
                wpcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                break;
            case 2:
                wpcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                break;
            default:
                wpcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wpcVar.invalidate();
                break;
        }
    }
}
