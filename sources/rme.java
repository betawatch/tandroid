// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rme implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tme b;

    public /* synthetic */ rme(tme tmeVar, byte b) {
        this.a = b;
        this.b = tmeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        tme tmeVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmeVar.a.setStyleMorphProgress(floatValue);
                tmeVar.x = floatValue;
                tmeVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmeVar.s = floatValue2;
                tmeVar.x = floatValue2;
                tmeVar.requestLayout();
                tmeVar.invalidate();
                break;
        }
    }
}
