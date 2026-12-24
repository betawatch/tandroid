// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e9c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g9c b;

    public /* synthetic */ e9c(g9c g9cVar, byte b) {
        this.a = b;
        this.b = g9cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        g9c g9cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g9cVar.a.setStyleMorphProgress(floatValue);
                g9cVar.x = floatValue;
                g9cVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g9cVar.s = floatValue2;
                g9cVar.x = floatValue2;
                g9cVar.requestLayout();
                g9cVar.invalidate();
                break;
        }
    }
}
