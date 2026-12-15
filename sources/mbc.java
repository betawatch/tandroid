// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mbc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ obc b;

    public /* synthetic */ mbc(obc obcVar, byte b) {
        this.a = b;
        this.b = obcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        obc obcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = obcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                break;
            default:
                obcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                obcVar.h();
                break;
        }
    }
}
