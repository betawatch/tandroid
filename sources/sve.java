// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sve implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uve b;

    public /* synthetic */ sve(uve uveVar, byte b) {
        this.a = b;
        this.b = uveVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        uve uveVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uveVar.a.setStyleMorphProgress(floatValue);
                uveVar.x = floatValue;
                uveVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uveVar.s = floatValue2;
                uveVar.x = floatValue2;
                uveVar.requestLayout();
                uveVar.invalidate();
                break;
        }
    }
}
