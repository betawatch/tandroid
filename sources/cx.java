// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx b;

    public /* synthetic */ cx(fx fxVar, byte b) {
        this.a = b;
        this.b = fxVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fx fxVar = this.b;
        switch (b) {
            case 0:
                fxVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxVar.c.invalidate();
                fxVar.u();
                fxVar.r();
                break;
            case 1:
                fxVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxVar.A();
                fxVar.u();
                fxVar.r();
                break;
            default:
                fxVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (!fxVar.n) {
                    fxVar.A();
                }
                fxVar.u();
                fxVar.r();
                break;
        }
    }
}
