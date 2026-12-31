// default package

import android.animation.ValueAnimator;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class su implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ su(l lVar, byte b) {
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
                lVar.u0.setTranslationY(((1.0f - floatValue) * pm.M(51.0f)) + lVar.t0);
                break;
        }
    }
}
