// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dpc b;

    public /* synthetic */ cpc(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                dpcVar.getClass();
                dpcVar.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dpcVar.a(dpcVar.S, dpcVar.T);
                break;
            default:
                dpcVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dpcVar.invalidate();
                break;
        }
    }
}
