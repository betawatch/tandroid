// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wab b;

    public /* synthetic */ tab(wab wabVar, byte b) {
        this.a = b;
        this.b = wabVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wab wabVar = this.b;
        switch (b) {
            case 0:
                wabVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wabVar.invalidate();
                break;
            case 1:
                wabVar.m(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                wabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wabVar.invalidate();
                break;
        }
    }
}
