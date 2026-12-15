// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oyb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qyb b;

    public /* synthetic */ oyb(qyb qybVar, byte b) {
        this.a = b;
        this.b = qybVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        qyb qybVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qybVar.a.setStyleMorphProgress(floatValue);
                qybVar.x = floatValue;
                qybVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qybVar.s = floatValue2;
                qybVar.x = floatValue2;
                qybVar.requestLayout();
                qybVar.invalidate();
                break;
        }
    }
}
