// default package

import android.animation.ValueAnimator;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ qu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.V(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lVar.d1 = floatValue;
                lVar.u0.setTranslationY(((1.0f - floatValue) * nm.M(51.0f)) + lVar.t0);
                break;
        }
    }
}
