// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7c b;

    public /* synthetic */ d7c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f7cVar.a.setStyleMorphProgress(floatValue);
                f7cVar.x = floatValue;
                f7cVar.requestLayout();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f7cVar.s = floatValue2;
                f7cVar.x = floatValue2;
                f7cVar.requestLayout();
                f7cVar.invalidate();
                break;
        }
    }
}
