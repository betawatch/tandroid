// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ rub(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                gvb gvbVar = uubVar.m0;
                gvbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar.V();
                break;
            default:
                gvb gvbVar2 = uubVar.m0;
                gvbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvbVar2.V();
                break;
        }
    }
}
