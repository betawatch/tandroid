// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dbc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fbc b;

    public /* synthetic */ dbc(fbc fbcVar, byte b) {
        this.a = b;
        this.b = fbcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        fbc fbcVar = this.b;
        switch (b) {
            case 0:
                ls1 ls1Var = fbcVar.f;
                ls1Var.setScaleX(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.setScaleY(Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                ls1Var.invalidate();
                break;
            default:
                fbcVar.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fbcVar.h();
                break;
        }
    }
}
