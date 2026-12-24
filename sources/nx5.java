// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ nx5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * rVar.getMeasuredHeight() * 0.5f;
                rVar.z0 = floatValue;
                rVar.w.setTranslationY(floatValue + rVar.y0);
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rVar.B0 = floatValue2;
                c0a c0aVar = rVar.Q;
                if (c0aVar != null) {
                    c0aVar.y(floatValue2);
                    break;
                }
                break;
        }
    }
}
