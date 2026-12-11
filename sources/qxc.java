// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qxc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hzc b;

    public /* synthetic */ qxc(hzc hzcVar, byte b) {
        this.a = b;
        this.b = hzcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        hzc hzcVar = this.b;
        switch (b) {
            case 0:
                hzcVar.T0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                hzcVar.Q0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hzcVar.c1();
                break;
        }
    }
}
