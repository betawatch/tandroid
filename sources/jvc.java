// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jvc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mvc b;

    public /* synthetic */ jvc(mvc mvcVar, byte b) {
        this.a = b;
        this.b = mvcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mvc mvcVar = this.b;
        switch (b) {
            case 0:
                mvcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mvcVar.invalidate();
                break;
            case 1:
                mvcVar.x = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                break;
            case 2:
                mvcVar.s = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                break;
            default:
                mvcVar.r = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mvcVar.invalidate();
                break;
        }
    }
}
