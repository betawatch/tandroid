// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw b;

    public /* synthetic */ pw(sw swVar, byte b) {
        this.a = b;
        this.b = swVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        sw swVar = this.b;
        switch (b) {
            case 0:
                swVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swVar.c.invalidate();
                swVar.t();
                swVar.r();
                break;
            case 1:
                swVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swVar.A();
                swVar.t();
                swVar.r();
                break;
            default:
                swVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!swVar.n) {
                    swVar.A();
                }
                swVar.t();
                swVar.r();
                break;
        }
    }
}
