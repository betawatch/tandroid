// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mue implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwe b;

    public /* synthetic */ mue(bwe bweVar, byte b) {
        this.a = b;
        this.b = bweVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bwe bweVar = this.b;
        switch (b) {
            case 0:
                bweVar.c1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                bweVar.T0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bweVar.m1();
                break;
        }
    }
}
