// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kcb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncb b;

    public /* synthetic */ kcb(ncb ncbVar, byte b) {
        this.a = b;
        this.b = ncbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ncb ncbVar = this.b;
        switch (b) {
            case 0:
                ncbVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncbVar.invalidate();
                break;
            case 1:
                ncbVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ncbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncbVar.invalidate();
                break;
        }
    }
}
